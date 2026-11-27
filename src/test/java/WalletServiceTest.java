import com.example.wallet.dto.WalletDtoRequest;
import com.example.wallet.dto.WalletDtoResponse;
import com.example.wallet.entity.OperationType;
import com.example.wallet.entity.Wallet;
import com.example.wallet.exception.InsufficientFundsException;
import com.example.wallet.exception.InvalidRequestException;
import com.example.wallet.repository.WalletRepository;
import com.example.wallet.service.WalletService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
@ExtendWith(MockitoExtension.class)
class WalletServiceTest {

    @Mock
    private WalletRepository repository;

    @InjectMocks
    private WalletService service;

    private static final UUID WALLET_ID = UUID.fromString("3b0fe34f-4c27-42e7-9abc-d7aa4475c21e");

    @Test
    void depositWorks() {
        UUID walletId = UUID.fromString("3b0fe34f-4c27-42e7-9abc-d7aa4475c21e");

        Wallet w = new Wallet();
        w.setId(walletId);
        w.setBalance(new BigDecimal("100"));

        when(repository.findById(walletId)).thenReturn(Optional.of(w));

        WalletDtoRequest req = new WalletDtoRequest();
        req.setWalletId(walletId.toString());
        req.setOperationType(OperationType.DEPOSIT);
        req.setAmount(new BigDecimal("50"));

        WalletDtoResponse res = service.updateBalance(req);

        assertEquals(walletId.toString(), res.getWalletId());
        assertEquals(new BigDecimal("150"), res.getBalance());
        verify(repository).save(w);
    }

    @Test
    void withdrawNotEnoughThrows() {
        Wallet w = new Wallet();
        w.setId(WALLET_ID);
        w.setBalance(new BigDecimal("100"));

        when(repository.findById(WALLET_ID)).thenReturn(Optional.of(w));

        WalletDtoRequest req = new WalletDtoRequest();
        req.setWalletId(WALLET_ID.toString());
        req.setOperationType(OperationType.WITHDRAW);
        req.setAmount(new BigDecimal("200"));

        assertThrows(InsufficientFundsException.class, () -> service.updateBalance(req));
        verify(repository, never()).save(w);
    }

    @Test
    void invalidAmountThrows() {
        WalletDtoRequest req = new WalletDtoRequest();
        req.setAmount(BigDecimal.ZERO);

        assertThrows(InvalidRequestException.class, () -> service.updateBalance(req));
    }

    @Test
    void unknownOperationThrows() {
        WalletDtoRequest req = new WalletDtoRequest();
        req.setWalletId(WALLET_ID.toString());
        req.setOperationType(null);

        assertThrows(InvalidRequestException.class, () -> service.updateBalance(req));
    }
}