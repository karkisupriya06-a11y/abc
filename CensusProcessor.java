
/**
 * Write a description of class hh here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class CensusProcessor {

    // SECTION B: CSV Parsing
    public static Student[] parseCSV(String[] csvData) {

        Student[] students = new Student[csvData.length - 1];
        int index = 0;

        for (int i = 1; i < csvData.length; i++) {
            String[] data = csvData[i].split(",");

            String name = data[0].trim();
            int age = Integer.parseInt(data[1].trim());
            String school = data[2].trim();
            int grade = Integer.parseInt(data[3].trim());
            String citizenship = data[4].trim();
            String phone = data[5].trim();

            students[index++] = new Student(
                    name, age, school, grade, citizenship, phone
            );
        }

        // Print all students
        for (Student s : students) {
            System.out.println(s);
        }

        return students;
    }

    // SECTION C: Citizenship Validation
    public static boolean isValidCitizenship(String cit) {
        if (cit.length() != 10) return false;
        if (cit.charAt(2) != '-') return false;

        for (int i = 0; i < cit.length(); i++) {
            if (i == 2) continue;
            if (!Character.isDigit(cit.charAt(i))) return false;
        }
        return true;
    }

    // SECTION D: Searching & Statistics
    public static Student[] findBySchool(Student[] students, String school) {
        int count = 0;
        for (Student s : students) {
            if (s.getSchool().equalsIgnoreCase(school)) count++;
        }

        Student[] result = new Student[count];
        int index = 0;

        for (Student s : students) {
            if (s.getSchool().equalsIgnoreCase(school)) {
                result[index++] = s;
            }
        }
        return result;
    }

    public static int countByGrade(Student[] students, int grade) {
        int count = 0;
        for (Student s : students) {
            if (s.getGrade() == grade) count++;
        }
        return count;
    }

    public static double averageAge(Student[] students) {
        int sum = 0;
        for (Student s : students) {
            sum += s.getAge();
        }
        return (double) sum / students.length;
    }

    public static Student findLongestName(Student[] students) {
        Student longest = students[0];
        for (Student s : students) {
            if (s.getName().length() > longest.getName().length()) {
                longest = s;
            }
        }
        return longest;
    }

    // SECTION E: Census Report
    public static String generateCensusReport(Student[] students) {

        StringBuilder report = new StringBuilder();
        int valid = 0, invalid = 0;

        report.append("===== NEPAL SCHOOL CENSUS REPORT =====\n");

        for (Student s : students) {
            if (isValidCitizenship(s.getCitizenship()))
                valid++;
            else
                invalid++;
        }

        report.append(String.format(
                "Total Students: %d | Valid: %d | Invalid: %d\n\n",
                students.length, valid, invalid
        ));

        report.append("Initials | Name | Age | Grade | Citizenship\n");
        report.append("---------------------------------------------\n");

        for (Student s : students) {
            report.append(String.format(
                    "%-6s | %-20s | %2d | %2d | %s\n",
                    s.getNameInitials(),
                    s.getName(),
                    s.getAge(),
                    s.getGrade(),
                    isValidCitizenship(s.getCitizenship()) ? "Valid" : "Invalid"
            ));
        }

        report.append("\nStatistics:\n");
        report.append(String.format("Average Age: %.2f\n", averageAge(students)));
        report.append("Longest Name: " + findLongestName(students).getName() + "\n");

        return report.toString();
    }

    // MAIN METHOD
    public static void main(String[] args) {

        String[] csvData = {
                "Name,Age,School,Grade,Citizenship,Phone",
                "Ram Bahadur Thapa,18,Itahari Int. College,12,01-0012345,9841234567",
                "Sita Kumari Rai,17,Itahari Int. College,11,01-0054321,9807654321",
                "Hari Prasad Sharma,19,ICK College,12,02-0098765,9812345678",
                "Gita Devi Tamang,16,ICP College,10,03-0011111,9800000000",
                "Bikash Kumar Limbu,18,Itahari Int. College,12,01-0077777,9841111111",
                "Anita Rai,17,ICK College,11,04-002222,981234",
                "Deepak Shah,20,ICP College,12,01-00ABCDE,9867890123"
        };

        Student[] students = parseCSV(csvData);

        System.out.println();
        System.out.println(generateCensusReport(students));
    }
}