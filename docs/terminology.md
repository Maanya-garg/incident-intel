# Terminology (anti-overclaiming)

Words matter in this project. The AI produces a hypothesis, not a fact, and the wording in the prompt, the API schema, the database columns and the UI must say so.

## Use / Avoid

| Use | Avoid |
|---|---|
| Likely root cause (AI hypothesis) | Root cause (unqualified) |
| Root-cause hypothesis | The cause is... |
| Suggested investigation / suggested fix | The fix |
| Observed timeline | Causal chain (unless stated in the logs) |
| Model's stated confidence | Probability / accuracy |
| Confirmed by developer | Verified (ambiguous) |
| Similar historical incident | Same incident |

## The one rule

The unqualified words "root cause" appear only next to a developer-confirmed value. This applies to the prompt, the API schema, the database columns and the UI labels.

## Names in code and data

| Name | Holds |
|---|---|
| `root_cause_hypothesis` | The AI's hypothesis (analysis JSON and the `incidents` column) |
| `confirmed_root_cause` | The root cause confirmed by the developer (`incidents` column) |
| `confirmed_resolution` | The resolution confirmed by the developer (`incidents` column) |

The AI hypothesis and the developer-confirmed values live in separate fields and are never mixed.

## Fixed labels

- "Observed timeline, based on available log entries." The timeline shows order, not proof of causes.
- "No similar historical incidents found" when retrieval returns nothing.
- "Seed example, not developer-confirmed" for incidents with `source = SEED`.

## Open questions

- The Blueprint says the system should answer "Insufficient evidence to determine the root cause" when logs are not enough, which uses the unqualified words "root cause". Decide the exact wording so it follows the one rule above.
- "Verified" is on the avoid list for developer confirmation, yet the backend does "evidence verification" of citations. Decide the UI wording for the citation check, so it is not confused with "Confirmed by developer".