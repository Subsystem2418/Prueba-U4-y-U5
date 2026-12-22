package cl.ufro.isoft.parking;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class AgreementDiscountTest {
        // Si el convenio es null o vacío, no hay descuento por convenio
        @Test
        void testAgreementDiscount() {
            AgreementDiscount discount = new AgreementDiscount(null);
            assertTrue(discount.getDiscountPercentage() == 0);

            discount = new AgreementDiscount("");
            assertTrue(discount.getDiscountPercentage() == 0);
        }

        // STUDENT descuenta 30 % y STAFF descuenta 50 %. Los decimales del monto final se descartan.
        @Test
        void testAgreementDiscountWithValidAgreements() {
            AgreementDiscount studentDiscount = new AgreementDiscount("STUDENT");
            assertTrue(studentDiscount.getDiscountPercentage() == 0.30);

            AgreementDiscount staffDiscount = new AgreementDiscount("STAFF");
            assertTrue(staffDiscount.getDiscountPercentage() == 0.50);
        }

        // Si las compras suman $20.000 o más, se rebajan $1.000 adicionales, después del convenio
        @Test
        void testAgreementDiscountWithPurchaseAmount() {
            AgreementDiscount discount = new AgreementDiscount("STUDENT");
            double purchaseAmount = 20000;
            double expectedDiscount = purchaseAmount * 0.30 + 1000; // 30% + $1000
            assertTrue(discount.calculateFinalAmount(purchaseAmount) == (purchaseAmount - expectedDiscount));

            discount = new AgreementDiscount("STAFF");
            purchaseAmount = 25000;
            expectedDiscount = purchaseAmount * 0.50 + 1000; // 50% + $1000
            assertTrue(discount.calculateFinalAmount(purchaseAmount) == (purchaseAmount - expectedDiscount));
        }

        // El monto final nunca es menor que $0.
        @Test
        void testFinalAmountNotNegative() {
            AgreementDiscount discount = new AgreementDiscount("STAFF");
            double purchaseAmount = 1000; // Monto menor que el descuento
            double finalAmount = discount.calculateFinalAmount(purchaseAmount);
            assertTrue(finalAmount >= 0);
        }

        // Un convenio desconocido, una tarifa negativa o un monto de compras negativo lanzan IllegalArgumentException.
        @Test
        void testInvalidAgreement() {
            assertThrows(IllegalArgumentException.class, () -> new AgreementDiscount("UnknownAgreement"));
            assertThrows(IllegalArgumentException.class, () -> new AgreementDiscount("STUDENT") {
                @Override
                public double getDiscountPercentage() {
                    return -0.1;
                }
            });

            assertThrows(IllegalArgumentException.class, () -> {
                AgreementDiscount discount = new AgreementDiscount("STUDENT");
                discount.calculateFinalAmount(-1000);
            });
        }
}