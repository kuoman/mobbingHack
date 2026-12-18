package mobbinghack.sketchpad;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

class SketchpadTest {
    @Test
    void showsContributionsUnderTheirAuthors() {
        var sketchpad = new Sketchpad();
        var human = new Participant("Human");
        var explorer = new Participant("Explorer");
        var reviewer = new Participant("Reviewer");

        var idea = new Contribution(explorer, ContributionKind.IDEA, "Give each booking a time slot.");
        var question = new Contribution(human, ContributionKind.QUESTION, "Can a booking span two slots?");
        var concern = new Contribution(reviewer, ContributionKind.CONCERN, "Two bookings can still overlap.");

        sketchpad.publish(idea);
        sketchpad.publish(question);
        sketchpad.publish(concern);

        assertAll(
                () -> assertEquals(List.of(idea), sketchpad.contributionsBy(explorer)),
                () -> assertEquals(List.of(question), sketchpad.contributionsBy(human)),
                () -> assertEquals(List.of(concern), sketchpad.contributionsBy(reviewer))
        );
    }
}
