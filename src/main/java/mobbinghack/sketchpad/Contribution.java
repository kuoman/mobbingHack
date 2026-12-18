package mobbinghack.sketchpad;

public record Contribution(Participant author, ContributionKind kind, String text) {
    boolean isBy(Participant participant) {
        return author.equals(participant);
    }
}
