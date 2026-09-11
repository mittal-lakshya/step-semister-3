public class Question_1 {

    static class MovieTicket {

        private String seatNumber;
        String screenId;
        protected double ticketPrice;
        public String movieTitle;


        public MovieTicket(
                String seatNumber,
                String screenId,
                double ticketPrice,
                String movieTitle
        ) {

            this.seatNumber = seatNumber;
            this.screenId = screenId;
            this.ticketPrice = ticketPrice;
            this.movieTitle = movieTitle;
        }
    }


    static class AccessChecker {

        public static String classifyAccess(
                String fieldModifier,
                String accessorContext
        ) {

            if (fieldModifier.equals("private")) {

                if (accessorContext.equals("SAME_CLASS")) {

                    return "ALLOWED";

                } else {

                    return "DENIED";
                }
            }


            if (fieldModifier.equals("default")) {

                if (accessorContext.equals("SAME_CLASS")
                        || accessorContext.equals("SAME_PACKAGE")) {

                    return "ALLOWED";

                } else {

                    return "DENIED";
                }
            }


            if (fieldModifier.equals("protected")) {

                if (accessorContext.equals("SAME_CLASS")
                        || accessorContext.equals("SAME_PACKAGE")) {

                    return "ALLOWED";

                } else {

                    return "DENIED";
                }
            }


            if (fieldModifier.equals("public")) {

                return "ALLOWED";
            }


            return "DENIED";
        }


        public static String summarizeBatch(
                String[][] attempts
        ) {

            int allowed = 0;
            int denied = 0;


            for (int i = 0; i < attempts.length; i++) {

                String modifier = attempts[i][0];
                String context = attempts[i][1];

                String result =
                        classifyAccess(
                                modifier,
                                context
                        );


                if (result.equals("ALLOWED")) {

                    allowed++;

                } else {

                    denied++;
                }
            }


            return "Allowed: "
                    + allowed
                    + " | Denied: "
                    + denied;
        }
    }


    public static void main(String[] args) {

        System.out.println(
                AccessChecker.classifyAccess(
                        "private",
                        "SAME_CLASS"
                )
        );


        System.out.println(
                AccessChecker.classifyAccess(
                        "protected",
                        "DIFFERENT_PACKAGE"
                )
        );


        String[][] attempts = {
                {"default", "SAME_PACKAGE"},
                {"default", "DIFFERENT_PACKAGE"},
                {"public", "DIFFERENT_PACKAGE"}
        };


        System.out.println(
                AccessChecker.summarizeBatch(
                        attempts
                )
        );
    }
}