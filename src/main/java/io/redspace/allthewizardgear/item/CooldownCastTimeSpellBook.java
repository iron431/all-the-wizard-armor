package io.redspace.allthewizardgear.item;

import io.redspace.ironsspellbooks.compat.Curios;
import io.redspace.ironsspellbooks.item.SpellBook;
import io.redspace.ironsspellbooks.item.weapons.AttributeContainer;
import io.redspace.ironsspellbooks.registries.AttributeRegistry;
import io.redspace.skillcasting.registry.SkillcastingAttributes;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

public class CooldownCastTimeSpellBook extends SpellBook {

    public CooldownCastTimeSpellBook(int spellSlots, double cooldown, double castTime) {
        super(spellSlots, new Item.Properties().stacksTo(1).rarity(Rarity.EPIC).fireResistant());
        withAttributes(Curios.SPELLBOOK_SLOT,
                new AttributeContainer(SkillcastingAttributes.COOLDOWN_REDUCTION, cooldown, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL),
                new AttributeContainer(SkillcastingAttributes.CAST_TIME_REDUCTION, castTime, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL),
                new AttributeContainer(AttributeRegistry.MAX_MANA, 300, AttributeModifier.Operation.ADD_VALUE)
        );
    }
}
