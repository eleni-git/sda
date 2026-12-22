package RenameMe.Rules;

public enum EndRuleType {
    OVERSHOOT_WINS(new PassedEndWinsRuleStrategy()),
    EXACT_END_BOUNCE(new BounceOnEndRuleStrategy());

    private final EndRuleStrategy strategy;

    EndRuleType(EndRuleStrategy strategy) {
        this.strategy = strategy;
    }

    public EndRuleStrategy strategy() {
        return strategy;
    }
}