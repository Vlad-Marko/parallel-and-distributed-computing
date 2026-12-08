package druzhytskyi.edu.uu.labs.lab4.part2;

import static edu.rice.pcdp.PCDP.isolated;

public final class BankTransactionsUsingObjectIsolation extends ThreadSafeBankTransaction {

    @Override
    public void issueTransfer(final int amount, final Account src, final Account dst) {
        isolated(src, dst, () -> {
            src.performTransfer(amount, dst);
        });
    }
}