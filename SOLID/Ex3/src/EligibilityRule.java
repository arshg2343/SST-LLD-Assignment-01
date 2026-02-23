public interface EligibilityRule {
    // Returns a failure reason string if the rule fails, or null if the rule
    // passes.
    String check(StudentProfile s);
}
