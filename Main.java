import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        GymnastDAO      gymnastDAO    = new GymnastDAO();
        CompetitionDAO  competitionDAO = new CompetitionDAO();
        AttendanceDAO   attendanceDAO  = new AttendanceDAO();
        FeePaymentDAO   feeDAO         = new FeePaymentDAO();
        InjuryDAO       injuryDAO      = new InjuryDAO();

        Scanner scanner = new Scanner(System.in);
        int choice      = 0;

        while (choice != 6) {
            System.out.println("\n==============================");
            System.out.println("  🤸 Gymnastics Management   ");
            System.out.println("         System              ");
            System.out.println("==============================");
            System.out.println("1. 🤸 Gymnast Management");
            System.out.println("2. 🏆 Competition & Score Tracker");
            System.out.println("3. 📅 Attendance Tracker");
            System.out.println("4. 💰 Fee Payment Tracker");
            System.out.println("5. 🩹 Injury & Health Tracker");
            System.out.println("6. 🚪 Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> gymnastMenu(gymnastDAO, scanner);
                case 2 -> competitionMenu(competitionDAO, scanner);
                case 3 -> attendanceMenu(attendanceDAO, scanner);
                case 4 -> feeMenu(feeDAO, scanner);
                case 5 -> injuryMenu(injuryDAO, scanner);
                case 6 -> System.out.println("Goodbye! 👋");
                default -> System.out.println("⚠️ Invalid choice.");
            }
        }
        scanner.close();
    }

    // ══════════════════════════════════════════════
    // 1. GYMNAST MENU
    // ══════════════════════════════════════════════
    static void gymnastMenu(GymnastDAO dao, Scanner scanner) {
        System.out.println("\n-- 🤸 Gymnast Management --");
        System.out.println("1. Add Gymnast");
        System.out.println("2. View All Gymnasts");
        System.out.println("3. Update Gymnast");
        System.out.println("4. Delete Gymnast");
        System.out.print("Enter choice: ");
        int c = scanner.nextInt();
        scanner.nextLine();

        switch (c) {
            case 1:
                System.out.print("Name          : "); String name  = scanner.nextLine();
                System.out.print("Age           : "); int age      = scanner.nextInt(); scanner.nextLine();
                System.out.print("Level         : "); String level = scanner.nextLine();
                System.out.print("Coach name    : "); String coach = scanner.nextLine();
                System.out.print("Training      : "); String train = scanner.nextLine();
                dao.addGymnast(name, age, level, coach, train);
                break;
            case 2:
                dao.viewAllGymnasts();
                break;
            case 3:
                System.out.print("ID to update  : "); int uid = scanner.nextInt(); scanner.nextLine();
                System.out.print("New level     : "); String nl = scanner.nextLine();
                System.out.print("New training  : "); String nt = scanner.nextLine();
                dao.updateGymnast(uid, nl, nt);
                break;
            case 4:
                System.out.print("ID to delete  : "); int did = scanner.nextInt();
                dao.deleteGymnast(did);
                break;
            default:
                System.out.println("⚠️ Invalid choice.");
        }
    }

    // ══════════════════════════════════════════════
    // 2. COMPETITION MENU
    // ══════════════════════════════════════════════
    static void competitionMenu(CompetitionDAO dao, Scanner scanner) {
        System.out.println("\n-- 🏆 Competition & Score Tracker --");
        System.out.println("1. Add Competition Record");
        System.out.println("2. View All Records");
        System.out.println("3. Search by Gymnast");
        System.out.println("4. Update Score & Rank");
        System.out.println("5. Delete Record");
        System.out.print("Enter choice: ");
        int c = scanner.nextInt();
        scanner.nextLine();

        switch (c) {
            case 1:
                System.out.print("Gymnast name      : "); String gn  = scanner.nextLine();
                System.out.print("Competition name  : "); String cn  = scanner.nextLine();
                System.out.print("Event type        : "); String et  = scanner.nextLine();
                System.out.print("Score             : "); double sc  = scanner.nextDouble(); scanner.nextLine();
                System.out.print("Rank position     : "); int rk     = scanner.nextInt(); scanner.nextLine();
                System.out.print("Competition date  : "); String cd  = scanner.nextLine();
                dao.addCompetition(gn, cn, et, sc, rk, cd);
                break;
            case 2:
                dao.viewAllCompetitions();
                break;
            case 3:
                System.out.print("Gymnast name to search: "); String sn = scanner.nextLine();
                dao.searchByGymnast(sn);
                break;
            case 4:
                System.out.print("ID to update  : "); int uid = scanner.nextInt();
                System.out.print("New score     : "); double ns = scanner.nextDouble();
                System.out.print("New rank      : "); int nr    = scanner.nextInt(); scanner.nextLine();
                dao.updateCompetition(uid, ns, nr);
                break;
            case 5:
                System.out.print("ID to delete  : "); int did = scanner.nextInt();
                dao.deleteCompetition(did);
                break;
            default:
                System.out.println("⚠️ Invalid choice.");
        }
    }

    // ══════════════════════════════════════════════
    // 3. ATTENDANCE MENU
    // ══════════════════════════════════════════════
    static void attendanceMenu(AttendanceDAO dao, Scanner scanner) {
        System.out.println("\n-- 📅 Attendance Tracker --");
        System.out.println("1. Mark Attendance");
        System.out.println("2. View All Attendance");
        System.out.println("3. Search by Gymnast");
        System.out.println("4. Update Attendance");
        System.out.println("5. Delete Attendance");
        System.out.print("Enter choice: ");
        int c = scanner.nextInt();
        scanner.nextLine();

        switch (c) {
            case 1:
                System.out.print("Gymnast name            : "); String gn = scanner.nextLine();
                System.out.print("Date (e.g. 2024-01-01)  : "); String dt = scanner.nextLine();
                System.out.print("Status (Present/Absent) : "); String st = scanner.nextLine();
                System.out.print("Remarks                 : "); String rm = scanner.nextLine();
                dao.markAttendance(gn, dt, st, rm);
                break;
            case 2:
                dao.viewAllAttendance();
                break;
            case 3:
                System.out.print("Gymnast name to search: "); String sn = scanner.nextLine();
                dao.searchAttendance(sn);
                break;
            case 4:
                System.out.print("ID to update    : "); int uid = scanner.nextInt(); scanner.nextLine();
                System.out.print("New status      : "); String ns = scanner.nextLine();
                System.out.print("New remarks     : "); String nr = scanner.nextLine();
                dao.updateAttendance(uid, ns, nr);
                break;
            case 5:
                System.out.print("ID to delete  : "); int did = scanner.nextInt();
                dao.deleteAttendance(did);
                break;
            default:
                System.out.println("⚠️ Invalid choice.");
        }
    }

    // ══════════════════════════════════════════════
    // 4. FEE PAYMENT MENU
    // ══════════════════════════════════════════════
    static void feeMenu(FeePaymentDAO dao, Scanner scanner) {
        System.out.println("\n-- 💰 Fee Payment Tracker --");
        System.out.println("1. Add Payment");
        System.out.println("2. View All Payments");
        System.out.println("3. Search by Gymnast");
        System.out.println("4. Update Payment");
        System.out.println("5. Delete Payment");
        System.out.print("Enter choice: ");
        int c = scanner.nextInt();
        scanner.nextLine();

        switch (c) {
            case 1:
                System.out.print("Gymnast name                      : "); String gn = scanner.nextLine();
                System.out.print("Amount paid                       : "); double am = scanner.nextDouble(); scanner.nextLine();
                System.out.print("Payment date (e.g. 2024-01-01)   : "); String pd = scanner.nextLine();
                System.out.print("Payment method (Cash/Card/Online) : "); String pm = scanner.nextLine();
                System.out.print("Payment status (Paid/Pending)     : "); String ps = scanner.nextLine();
                dao.addPayment(gn, am, pd, pm, ps);
                break;
            case 2:
                dao.viewAllPayments();
                break;
            case 3:
                System.out.print("Gymnast name to search: "); String sn = scanner.nextLine();
                dao.searchPayment(sn);
                break;
            case 4:
                System.out.print("ID to update    : "); int uid = scanner.nextInt();
                System.out.print("New amount      : "); double na = scanner.nextDouble(); scanner.nextLine();
                System.out.print("New status      : "); String ns = scanner.nextLine();
                dao.updatePayment(uid, na, ns);
                break;
            case 5:
                System.out.print("ID to delete  : "); int did = scanner.nextInt();
                dao.deletePayment(did);
                break;
            default:
                System.out.println("⚠️ Invalid choice.");
        }
    }

    // ══════════════════════════════════════════════
    // 5. INJURY MENU
    // ══════════════════════════════════════════════
    static void injuryMenu(InjuryDAO dao, Scanner scanner) {
        System.out.println("\n-- 🩹 Injury & Health Tracker --");
        System.out.println("1. Add Injury Record");
        System.out.println("2. View All Injuries");
        System.out.println("3. Search by Gymnast");
        System.out.println("4. Update Injury");
        System.out.println("5. Delete Injury");
        System.out.print("Enter choice: ");
        int c = scanner.nextInt();
        scanner.nextLine();

        switch (c) {
            case 1:
                System.out.print("Gymnast name                      : "); String gn = scanner.nextLine();
                System.out.print("Injury type                       : "); String it = scanner.nextLine();
                System.out.print("Injury date (e.g. 2024-01-01)    : "); String id = scanner.nextLine();
                System.out.print("Severity (Mild/Moderate/Severe)  : "); String sv = scanner.nextLine();
                System.out.print("Treatment                         : "); String tr = scanner.nextLine();
                System.out.print("Recovery date (e.g. 2024-01-15)  : "); String rd = scanner.nextLine();
                dao.addInjury(gn, it, id, sv, tr, rd);
                break;
            case 2:
                dao.viewAllInjuries();
                break;
            case 3:
                System.out.print("Gymnast name to search: "); String sn = scanner.nextLine();
                dao.searchInjury(sn);
                break;
            case 4:
                System.out.print("ID to update        : "); int uid = scanner.nextInt(); scanner.nextLine();
                System.out.print("New treatment       : "); String nt = scanner.nextLine();
                System.out.print("New recovery date   : "); String nr = scanner.nextLine();
                dao.updateInjury(uid, nt, nr);
                break;
            case 5:
                System.out.print("ID to delete  : "); int did = scanner.nextInt();
                dao.deleteInjury(did);
                break;
            default:
                System.out.println("⚠️ Invalid choice.");
        }
    }
}