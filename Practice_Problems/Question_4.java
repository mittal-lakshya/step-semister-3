public class Question_4 {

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

            return "General | Books: "
                    + booksBorrowed;
        }
    }


    static class StudentMember
            extends LibraryMember {

        String course;


        public StudentMember(
                String memberId,
                int borrowLimit,
                String course
        ) {

            super(
                    memberId,
                    borrowLimit
            );

            this.course = course;
        }


        @Override
        public String displayInfo() {

            return "Student | Course: "
                    + course
                    + " | Books: "
                    + booksBorrowed;
        }
    }


    public static String batchPrint(
            LibraryMember[] members
    ) {

        StringBuilder result =
                new StringBuilder();


        for (int i = 0; i < members.length; i++) {

            result.append(
                    members[i].displayInfo()
            );


            if (members[i]
                    instanceof StudentMember) {

                StudentMember student =
                        (StudentMember) members[i];


                result.append(
                        " [Course via downcast: "
                        + student.course
                        + "]"
                );
            }


            result.append(" | ");
        }


        return result.toString();
    }


    public static void main(String[] args) {

        LibraryMember member =
                new LibraryMember(
                        "LB5",
                        3
                );


        StudentMember student =
                new StudentMember(
                        "STU6",
                        3,
                        "ECE"
                );


        LibraryMember[] members = {
                member,
                student
        };


        System.out.println(
                batchPrint(members)
        );
    }
}