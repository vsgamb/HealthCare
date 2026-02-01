//package org.healthcare.dao;
//
//import org.healthcare.models.TransactionStatus;
//import org.healthcare.models.response.TransactionResponse;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//
//import java.time.Instant;
//import java.util.Optional;
//import java.util.concurrent.CountDownLatch;
//import java.util.concurrent.ExecutorService;
//import java.util.concurrent.Executors;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//class InMemoryTransactionRepositoryTest {
//
//    private InMemoryTransactionRepository repository;
//
//    @BeforeEach
//    void setUp() {
//        repository = new InMemoryTransactionRepository();
//    }
//
//    private TransactionResponse createTxn(String orderId, String txnId) {
//        return new TransactionResponse.Builder()
//                .status(TransactionStatus.SUCCESS)
//                .createdAt(Instant.now())
//                .transactionId(txnId)
//                .orderId(orderId)
//                .amount(100.0)
//                .gateway("razorpay")
//                .build();
//    }
//
//    @Test
//    void save_shouldStoreTransaction() {
//        TransactionResponse txn = createTxn("ORD1", "TXN1");
//
//        repository.save(txn);
//
//        Optional<TransactionResponse> result =
//                repository.findLatestByOrderID("ORD1");
//
//        assertTrue(result.isPresent());
//        assertEquals("TXN1", result.get().getTransactionId());
//    }
//
//    @Test
//    void findLatestByOrderID_shouldReturnLatestTransaction() {
//        TransactionResponse txn1 = createTxn("ORD2", "TXN1");
//        TransactionResponse txn2 = createTxn("ORD2", "TXN2");
//
//        repository.save(txn1);
//        repository.save(txn2);
//
//        Optional<TransactionResponse> result =
//                repository.findLatestByOrderID("ORD2");
//
//        assertTrue(result.isPresent());
//        assertEquals("TXN2", result.get().getTransactionId());
//    }
//
//    @Test
//    void findLatestByOrderID_shouldReturnEmptyForUnknownOrder() {
//        Optional<TransactionResponse> result =
//                repository.findLatestByOrderID("UNKNOWN");
//
//        assertFalse(result.isPresent());
//    }
//
//    @Test
//    void findLatestByOrderID_shouldReturnEmptyIfNoTransactions() {
//        Optional<TransactionResponse> result =
//                repository.findLatestByOrderID("ORD3");
//
//        assertTrue(result.isEmpty());
//    }
//
//    @Test
//    void concurrentSave_shouldNotThrowAndReturnLatest() throws InterruptedException {
//        int threads = 10;
//        ExecutorService executor = Executors.newFixedThreadPool(threads);
//        CountDownLatch latch = new CountDownLatch(threads);
//
//        for (int i = 0; i < threads; i++) {
//            final int idx = i;
//            executor.submit(() -> {
//                repository.save(createTxn("ORD_CONCURRENT", "TXN_" + idx));
//                latch.countDown();
//            });
//        }
//
//        latch.await();
//        executor.shutdown();
//
//        Optional<TransactionResponse> result =
//                repository.findLatestByOrderID("ORD_CONCURRENT");
//
//        assertTrue(result.isPresent());
//        assertNotNull(result.get().getTransactionId());
//    }
//}