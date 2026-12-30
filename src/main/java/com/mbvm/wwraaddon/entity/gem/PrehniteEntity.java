package com.mbvm.wwraaddon.entity.gem;

import com.mbvm.wwraaddon.item.AddonItems;
import com.fodk.gemcolony.entity.custom.gem.ability.GemAbility;
import com.fodk.gemcolony.entity.custom.gem.base.GemEntity;
import com.fodk.gemcolony.util.ColorUtil;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import java.awt.*;

//A GEM SHOULD EXTEND GemEntity
public class PrehniteEntity extends GemEntity {

    private static final Color darkSkin = new Color(156, 168, 144);
    private static final Color lightSkin = new Color(237, 255, 219);
    private static final Color darkOutfit = new Color(36, 39, 53);
    private static final Color lightOutfit = new Color(128, 140, 188);
    private static final Color darkInsignia = new Color(96, 91, 96);
    private static final Color lightInsignia = new Color(166, 157, 168);
    private static final Color darkHair = new Color(15, 19, 33);
    private static final Color lightHair = new Color(53, 67, 114);
    private static final Color darkVisor = new Color(170, 79, 239);
    private static final Color lightVisor = new Color(202, 132, 255);

    public PrehniteEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level);
    }

    // ONLY MODIFY THE ATTRIBUTES HERE
    private static final double MAX_HEALTH = 10D;
    private static final double MOVEMENT_SPEED = 0.19D;
    private static final double ATTACK_DAMAGE = 0.0D;
    private static final double ATTACK_SPEED = 1.0D;

    public static AttributeSupplier.Builder createAttributes(){
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, MAX_HEALTH)
                .add(Attributes.MOVEMENT_SPEED, MOVEMENT_SPEED)
                .add(Attributes.ATTACK_DAMAGE, ATTACK_DAMAGE)
                .add(Attributes.ATTACK_SPEED, ATTACK_SPEED);
    }

    @Override
    public double getBaseMaxHealth() {
        return MAX_HEALTH;
    }
    @Override
    public double getBaseAttackDamage() {
        return ATTACK_DAMAGE;
    }
    @Override
    public double getBaseMovementSpeed() {
        return MOVEMENT_SPEED;
    }
    @Override
    public double getBaseAttackSpeed() {
        return ATTACK_SPEED;
    }

    @Override
    public Item getGemItem() {
        return AddonItems.PREHNITE_GEM.get();
    }

    @Override
    public int getMaxOutfits() {
        return 1;
    }

    @Override
    public int getMaxInsignias() {
        return 1;
    }

    @Override
    public int getMaxHairstyles() {
        return 1;
    }

    @Override
    public int getMaxMarkings() {
        return 0;
    }

    @Override
    public int getMaxVisors() {
        return 0;
    }

    @Override
    public Color generateGemColor() {
        return ColorUtil.lerpColor(lightSkin, darkSkin, random.nextFloat());
    }

    @Override
    public Color generateOutfitColor() {
        return ColorUtil.lerpColor(lightOutfit, darkOutfit, random.nextFloat());
    }

    @Override
    public Color generateInsigniaColor() {
        return ColorUtil.lerpColor(lightInsignia, darkInsignia, random.nextFloat());
    }

    @Override
    public Color generateHairColor() {
        return ColorUtil.lerpColor(lightHair, darkHair, random.nextFloat());
    }

    @Override
    public Color generateMarkingsColor() {
        return Color.black;
    }

    @Override
    public Color generateVisorColor() {
        return ColorUtil.lerpColor(lightVisor, darkVisor, random.nextFloat());
    }

    @Override
    protected int getInventorySize() {
        float qualityModifier = entityData.get(QUALITY) == 0 ? 0.5f : entityData.get(QUALITY) == 2 ? 1.5f : 1f;
        return (int) (30 * qualityModifier);
    }

    //3 MIN
    @Override
    public int getReformTime(){
        float modifier = entityData.get(QUALITY) == 0 ? 0.9f : entityData.get(QUALITY) == 1 ? 1f : 1.1f;
        return (int)(1600f * modifier);
    }

    @Override
    public String getGemTypeName() {
        return "Prehnite";
    }

    @Override
    protected void initializeAbilities() {
        addAbility(GemAbility.TECHNICIAN);
    }

    @Override
    public float getBaseModelSize() {
        return 0.5f;
    }
}
