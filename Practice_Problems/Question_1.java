public class Question_1 {

    static class LibraryMember {

        String memberId;
        int borrowLimit;
        int booksBorrowed;


        public LibraryMember(
                String memberId,
                int borrowLimit
        ) {

            if (memberId == null
                    || memberId.trim().isEmpty()
                    || memberId.length() < 4) {

                throw new IllegalArgumentException(
                        "Invalid member ID"
                );
            }

            this.memberId = memberId;
            this.borrowLimit = borrowLimit;
            this.booksBorrowed = 0;
        }


        public void borrowBook() {

            if (booksBorrowed < borrowLimit) {

                booksBorrowed++;
            }
        }


        public int getBooksBorrowed() {

            return booksBorrowed;
        }


        public String displayInfo() {

            return "General Member | Books Borrowed: "
                    + booksBorrowed;
        }
    }


    static class StudentMember extends LibraryMember {

        String course;


        public StudentMember(
                String memberId,
                int borrowLimit,
                String course
        ) {

            super(memberId, borrowLimit);

            this.course = course;
        }


        @Override
        public String displayInfo() {

            return "Student Member | Course: "
                    + course
                    + " | Books Borrowed: "
                    + booksBorrowed;
        }
    }


    public static String enrollBatch(
            String[] memberIds,
            int borrowLimit
    ) {

        int enrolled = 0;
        int rejected = 0;


        for (int i = 0; i < memberIds.length; i++) {

            try {

                LibraryMember member =
                        new LibraryMember(
                                memberIds[i],
                                borrowLimit
                        );

                enrolled++;

            } catch (IllegalArgumentException e) {

                rejected++;
            }
        }


        return "Enrolled: "
                + enrolled
                + " | Rejected: "
                + rejected;
    }


    public static void main(String[] args) {

        LibraryMember member =
                new LibraryMember(
                        "STU1",
                        3
                );


        StudentMember student =
                new StudentMember(
                        "STU10",
                        3,
                        "CSE"
                );


        student.borrowBook();
        student.borrowBook();


        System.out.println(
                student.getBooksBorrowed()
        );


        String[] memberIds = {
                "STU1",
                "LB1",
                "STU2",
                " ",
                "STU3"
        };


        System.out.println(
                enrollBatch(
                        memberIds,
                        3
                )
        );
    }
}