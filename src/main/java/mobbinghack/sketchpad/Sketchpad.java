package mobbinghack.sketchpad;

import java.util.ArrayList;
import java.util.List;

public final class Sketchpad {
    private final List<Contribution> contributions = new ArrayList<>();

    public void publish(Contribution contribution) {
        contributions.add(contribution);
    }

    public List<Contribution> contributionsBy(Participant participant) {
        return contributions.stream()
                .filter(contribution -> contribution.isBy(participant))
                .toList();
    }
}
