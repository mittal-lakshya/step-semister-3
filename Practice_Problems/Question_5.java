public class Question_5 {

    static abstract class DeliveryNote {

        public DeliveryNote() {

        }


        public abstract String confirmDelivery();


        public String confirmDelivery(
                String signature
        ) {

            return confirmDelivery()
                    + ", signed by "
                    + signature;
        }
    }


    static class ParcelNote
            extends DeliveryNote {

        String trackingId;


        public ParcelNote(
                String trackingId
        ) {

            this.trackingId = trackingId;
        }


        @Override
        public String confirmDelivery() {

            return "Parcel "
                    + trackingId
                    + " delivered";
        }
    }


    static class LetterNote
            extends DeliveryNote {

        String trackingId;


        public LetterNote(
                String trackingId
        ) {

            this.trackingId = trackingId;
        }


        @Override
        public String confirmDelivery() {

            return "Letter "
                    + trackingId
                    + " delivered";
        }
    }


    public static void logAll(
            DeliveryNote[] notes
    ) {

        for (int i = 0; i < notes.length; i++) {

            System.out.println(
                    notes[i].confirmDelivery()
            );
        }
    }


    public static void main(String[] args) {

        ParcelNote p =
                new ParcelNote(
                        "TRK-1"
                );


        LetterNote l =
                new LetterNote(
                        "TRK-2"
                );


        System.out.println(
                p.confirmDelivery()
        );


        System.out.println(
                p.confirmDelivery(
                        "J. Smith"
                )
        );


        DeliveryNote ref = p;


        DeliveryNote[] notes = {
                ref,
                l
        };


        logAll(notes);
    }
}