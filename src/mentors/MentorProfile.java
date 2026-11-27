package mentors;

import java.time.DayOfWeek;
import java.util.List;
import java.util.Set;

public record MentorProfile(
        String firstName,
        String lastName,
        String company,
        String position,
        int yearsExperience,
        Set<DayOfWeek> availableDays,
        List<String> skills
) {
}
