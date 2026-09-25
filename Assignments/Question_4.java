public class Question_4 {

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

            return "Standard | Sessions: "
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

            return "Premium | Trainer: "
                    + trainerName
                    + " | Sessions: "
                    + sessionsAttended;
        }
    }


    public static String batchPrint(
            GymMember[] members
    ) {

        StringBuilder result =
                new StringBuilder();


        for (int i = 0; i < members.length; i++) {

            result.append(
                    members[i].displayInfo()
            );


            if (members[i]
                    instanceof PremiumMember) {

                PremiumMember premium =
                        (PremiumMember) members[i];


                result.append(
                        " [Trainer via downcast: "
                        + premium.trainerName
                        + "]"
                );
            }


            result.append(" | ");
        }


        return result.toString();
    }


    public static void main(String[] args) {

        GymMember member =
                new GymMember(
                        "MEM6",
                        1000
                );


        PremiumMember premium =
                new PremiumMember(
                        "MEM7",
                        2000,
                        "Coach Riya"
                );


        GymMember[] members = {
                member,
                premium
        };


        System.out.println(
                batchPrint(
                        members
                )
        );
    }
}