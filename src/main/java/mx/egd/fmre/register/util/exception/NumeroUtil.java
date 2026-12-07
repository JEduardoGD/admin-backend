package mx.egd.fmre.register.util.exception;

import java.util.Random;

public abstract class NumeroUtil {
    public static final int getNexIntVerificaionRand() {
        Random random = new Random();
        // 1 is inclusive, 101 is exclusive (generates 1 to 100)
        return random.nextInt(11_111_111, 99_999_999);
    }
}
