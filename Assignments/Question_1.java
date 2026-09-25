public class Question_1 {

    static class GymMember {

        String memberId;
        int monthlyFee;
        int sessionsAttended;


        public GymMember(
                String memberId,
                int monthlyFee
        ) {

            if (memberId == null
                    || memberId.trim().isEmpty()
                    || memberId.length() < 4) {

                throw new IllegalArgumentException(
                        "Invalid member ID"
                );
            }

            this.memberId = memberId;
            this.monthlyFee = monthlyFee;
            this.sessionsAttended = 0;
        }


        public void attendSession() {

            sessionsAttended++;
        }


        public int getSessionsAttended() {

            return sessionsAttended;
        }


        public String displayInfo() {

            return "Standard Member | Sessions: "
                    + sessionsAttended;
        }
    }


    static class PremiumMember
            extends GymMember {

        String trainerName;


        public PremiumMember(
                String memberId,
                int monthlyFee,
                String trainerName
        ) {

            super(
                    memberId,
                    monthlyFee
            );

            this.trainerName = trainerName;
        }


        @Override
        public String displayInfo() {

            return "Premium Member | Trainer: "
                    + trainerName
                    + " | Sessions: "
                    + sessionsAttended;
        }
    }


    public static String signUpBatch(
            String[] memberIds,
            int monthlyFee
    ) {

        int signedUp = 0;
        int rejected = 0;


        for (int i = 0; i < memberIds.length; i++) {

            try {

                GymMember member =
                        new GymMember(
                                memberIds[i],
                                monthlyFee
                        );

                signedUp++;

            } catch (IllegalArgumentException e) {

                rejected++;
            }
        }


        return "Signed Up: "
                + signedUp
                + " | Rejected: "
                + rejected;
    }


    public static void main(String[] args) {

        GymMember member =
                new GymMember(
                        "MEM1",
                        1000
                );


        PremiumMember premium =
                new PremiumMember(
                        "MEM01",
                        2000,
                        "Coach Riya"
                );


        premium.attendSession();
        premium.attendSession();


        System.out.println(
                premium.getSessionsAttended()
        );


        String[] memberIds = {
                "MEM1",
                "GM1",
                "MEM2",
                " ",
                "MEM3"
        };


        System.out.println(
                signUpBatch(
                        memberIds,
                        1000
                )
        );
    }
}