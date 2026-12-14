package bo;

import entity.Student;
import entity.StudentReport;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class StudentManager {

    private final List<Student> students;

    public StudentManager() {
        this.students = new ArrayList<>();
    }

    public int size() {
        return students.size();
    }

    public boolean isEmpty() {
        return students.isEmpty();
    }

    public String findNameById(final String studentId) {
        for (Student student : students) {
            if (student.getId().equalsIgnoreCase(studentId)) {
                return student.getStudentName();
            }
        }
        return null;
    }

    public boolean isDuplicateRecord(final String studentId,
            final String semester, final String courseName,
            final Student excluded) {
        for (Student student : students) {
            if (student == excluded) {
                continue;
            }
            boolean sameId = student.getId().equalsIgnoreCase(studentId);
            boolean sameSemester =
                    student.getSemester().equalsIgnoreCase(semester);
            boolean sameCourse =
                    student.getCourseName().equalsIgnoreCase(courseName);
            if (sameId && sameSemester && sameCourse) {
                return true;
            }
        }
        return false;
    }

    public void addStudent(final Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null.");
        }
        String existingName = findNameById(student.getId());
        if (existingName != null
                && !existingName.equalsIgnoreCase(student.getStudentName())) {
            throw new IllegalArgumentException(
                    "ID '" + student.getId()
                    + "' already belongs to '" + existingName + "'.");
        }
        if (isDuplicateRecord(student.getId(), student.getSemester(),
                student.getCourseName(), null)) {
            throw new IllegalArgumentException(
                    "Duplicate record: this student is already enrolled in "
                    + student.getCourseName() + " for semester "
                    + student.getSemester() + ".");
        }
        students.add(student);
    }

    public List<Student> findAndSortByName(final String keyword) {
        String search = "";
        if (keyword != null) {
            search = keyword.trim().toLowerCase();
        }
        List<Student> matched = new ArrayList<>();
        for (Student student : students) {
            if (student.getStudentName().toLowerCase().contains(search)) {
                matched.add(student);
            }
        }
        Collections.sort(matched, new Comparator<Student>() {
            @Override
            public int compare(final Student first, final Student second) {
                int nameOrder = first.getStudentName()
                        .compareToIgnoreCase(second.getStudentName());
                if (nameOrder != 0) {
                    return nameOrder;
                }
                int semesterOrder = first.getSemester()
                        .compareToIgnoreCase(second.getSemester());
                if (semesterOrder != 0) {
                    return semesterOrder;
                }
                return first.getCourseName()
                        .compareToIgnoreCase(second.getCourseName());
            }
        });
        return matched;
    }

    public List<Student> findById(final String studentId) {
        List<Student> matched = new ArrayList<>();
        for (Student student : students) {
            if (student.getId().equalsIgnoreCase(studentId)) {
                matched.add(student);
            }
        }
        return matched;
    }

    public void updateStudent(final Student target,
            final Student updatedData) {
        if (target == null || updatedData == null) {
            throw new IllegalArgumentException("Update target cannot be null.");
        }
        if (isDuplicateRecord(target.getId(), updatedData.getSemester(),
                updatedData.getCourseName(), target)) {
            throw new IllegalArgumentException(
                    "Update failed: duplicate record for semester "
                    + updatedData.getSemester() + " and course "
                    + updatedData.getCourseName() + ".");
        }
        String newName = updatedData.getStudentName();
        target.setSemester(updatedData.getSemester());
        target.setCourseName(updatedData.getCourseName());
        for (Student student : students) {
            if (student.getId().equalsIgnoreCase(target.getId())) {
                student.setStudentName(newName);
            }
        }
    }

    public boolean deleteStudent(final Student target) {
        return students.remove(target);
    }

    public List<StudentReport> generateReport() {
        Map<String, Integer> countMap = new LinkedHashMap<>();
        Map<String, String> nameMap = new LinkedHashMap<>();
        Map<String, String> courseMap = new LinkedHashMap<>();

        for (Student student : students) {
            String key = student.getId().toUpperCase() + "|"
                    + student.getCourseName().toUpperCase();
            Integer currentCount = countMap.get(key);
            if (currentCount == null) {
                countMap.put(key, 1);
                nameMap.put(key, student.getStudentName());
                courseMap.put(key, student.getCourseName());
            } else {
                countMap.put(key, currentCount + 1);
            }
        }

        List<StudentReport> reports = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : countMap.entrySet()) {
            String key = entry.getKey();
            reports.add(new StudentReport(
                    nameMap.get(key), courseMap.get(key), entry.getValue()));
        }
        return reports;
    }
}
