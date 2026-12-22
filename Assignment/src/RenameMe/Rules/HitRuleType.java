package RenameMe.Rules;

public enum HitRuleType {
    IGNORE(new IgnoreHitRuleStrategy()), //double check naming convention on enums
    FORFEIT(new ForfeitOnHitRuleStrategy());

    private final HitRuleStrategy strategy;

    HitRuleType(HitRuleStrategy strategy) {
        this.strategy = strategy;
    }

    public HitRuleStrategy strategy() {
        return strategy;
    }
}