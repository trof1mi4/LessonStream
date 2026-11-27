package mentors;

import java.time.DayOfWeek;
import java.util.Set;

public record MentorFilters(
        String company,
        Integer minYearsExperience,
        Set<DayOfWeek> preferredDays,
        Set<String> requiredSkills
) {
}
