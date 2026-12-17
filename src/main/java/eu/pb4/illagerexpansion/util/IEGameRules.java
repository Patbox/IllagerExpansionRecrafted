package eu.pb4.illagerexpansion.util;


import eu.pb4.polymer.core.api.other.PolymerGameRule;
import net.fabricmc.fabric.api.gamerule.v1.GameRuleBuilder;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.gamerules.GameRule;
import net.minecraft.world.level.gamerules.GameRuleCategory;

public class IEGameRules {
    public static final GameRule<Double> XP_COST_BOOK_MULTIPLIER = polymer(GameRuleBuilder.forDouble(1/ 3f)
                    .minValue(0d).category(GameRuleCategory.MISC)
            .buildAndRegister(Identifier.parse("illagerexp:xp_cost_book_multiplier")));

    public static final GameRule<Double> XP_COST_ITEM_MULTIPLIER = polymer(GameRuleBuilder.forDouble(1/ 5f)
            .minValue(0d).category(GameRuleCategory.MISC)
            .buildAndRegister(Identifier.parse("illagerexp:xp_cost_item_multiplier")));

    public static final GameRule<Double> XP_COST_BOOK_MIN = polymer(GameRuleBuilder.forDouble(8)
            .minValue(0d).category(GameRuleCategory.MISC)
            .buildAndRegister(Identifier.parse("illagerexp:xp_minimal_cost_book")));

    public static final GameRule<Double> XP_COST_ITEM_MIN = polymer(GameRuleBuilder.forDouble(4)
            .minValue(0d).category(GameRuleCategory.MISC)
            .buildAndRegister(Identifier.parse("illagerexp:xp_minimal_cost_item")));

    public static final GameRule<Integer> XP_COST_MAX = polymer(GameRuleBuilder.forInteger(35)
            .minValue(0).category(GameRuleCategory.MISC)
            .buildAndRegister(Identifier.parse("illagerexp:xp_cost_max")));

    public static <T> GameRule<T> polymer(GameRule<T> rule) {
        PolymerGameRule.registerOverlay(rule);
        return rule;
    }

    public static void register() {}
}
