// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.ritual.types;

import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.ITextComponent;
import WayofTime.bloodmagic.ritual.EnumRuneType;
import WayofTime.bloodmagic.ritual.RitualComponent;
import java.util.function.Consumer;
import net.minecraft.util.EnumFacing;
import java.util.Iterator;
import java.util.List;
import net.minecraft.world.World;
import WayofTime.bloodmagic.demonAura.WorldDemonWillHandler;
import WayofTime.bloodmagic.util.Utils;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import WayofTime.bloodmagic.soul.EnumDemonWillType;
import WayofTime.bloodmagic.ritual.IMasterRitualStone;
import WayofTime.bloodmagic.ritual.AreaDescriptor;
import net.minecraft.util.math.BlockPos;
import WayofTime.bloodmagic.ritual.RitualRegister;
import WayofTime.bloodmagic.ritual.Ritual;

@RitualRegister("speed")
public class RitualSpeed extends Ritual
{
    public static final String SPEED_RANGE = "sanicRange";
    public static final double vengefulWillDrain = 0.05;
    public static final double destructiveWillDrain = 0.05;
    public static final double rawWillDrain = 0.1;
    
    public RitualSpeed() {
        super("ritualSpeed", 0, 1000, "ritual.bloodmagic.speedRitual");
        this.addBlockRange("sanicRange", new AreaDescriptor.Rectangle(new BlockPos(-2, 1, -2), new BlockPos(2, 5, 2)));
        this.setMaximumVolumeAndDistanceOfRange("sanicRange", 0, 2, 5);
    }
    
    @Override
    public void performRitual(final IMasterRitualStone masterRitualStone) {
        final World world = masterRitualStone.getWorldObj();
        final int currentEssence = masterRitualStone.getOwnerNetwork().getCurrentEssence();
        if (currentEssence < this.getRefreshCost()) {
            masterRitualStone.getOwnerNetwork().causeNausea();
            return;
        }
        final BlockPos pos = masterRitualStone.getBlockPos();
        final List<EnumDemonWillType> willConfig = masterRitualStone.getActiveWillConfig();
        final double corrosiveWill = this.getWillRespectingConfig(world, pos, EnumDemonWillType.CORROSIVE, willConfig);
        double destructiveWill = this.getWillRespectingConfig(world, pos, EnumDemonWillType.DESTRUCTIVE, willConfig);
        double rawWill = this.getWillRespectingConfig(world, pos, EnumDemonWillType.DEFAULT, willConfig);
        final double steadfastWill = this.getWillRespectingConfig(world, pos, EnumDemonWillType.STEADFAST, willConfig);
        double vengefulWill = this.getWillRespectingConfig(world, pos, EnumDemonWillType.VENGEFUL, willConfig);
        final AreaDescriptor speedRange = masterRitualStone.getBlockRange("sanicRange");
        double vengefulDrain = 0.0;
        double destructiveDrain = 0.0;
        double rawDrain = 0.0;
        if (rawWill < 0.1) {
            rawWill = 0.0;
        }
        for (final EntityLivingBase entity : world.func_72872_a((Class)EntityLivingBase.class, speedRange.getAABB(masterRitualStone.getBlockPos()))) {
            if (entity.func_70093_af()) {
                continue;
            }
            final boolean transportChildren = destructiveWill < 0.05;
            final boolean transportAdults = vengefulWill < 0.05;
            if (entity.func_70631_g_() && !transportChildren) {
                continue;
            }
            if (!entity.func_70631_g_() && !transportAdults) {
                continue;
            }
            if (entity instanceof EntityPlayer && (transportChildren ^ transportAdults)) {
                continue;
            }
            if (!transportChildren) {
                destructiveWill -= 0.05;
                destructiveDrain += 0.05;
            }
            if (!transportAdults) {
                vengefulWill -= 0.05;
                vengefulDrain += 0.05;
            }
            final double motionY = this.getVerticalSpeedForWill(rawWill);
            final double speed = this.getHorizontalSpeedForWill(rawWill);
            final EnumFacing direction = masterRitualStone.getDirection();
            if (rawWill >= 0.1) {
                rawWill -= 0.1;
                rawDrain += 0.1;
            }
            entity.field_70181_x = motionY;
            entity.field_70143_R = 0.0f;
            switch (direction) {
                case NORTH: {
                    entity.field_70159_w = 0.0;
                    entity.field_70181_x = motionY;
                    entity.field_70179_y = -speed;
                    break;
                }
                case SOUTH: {
                    entity.field_70159_w = 0.0;
                    entity.field_70181_x = motionY;
                    entity.field_70179_y = speed;
                    break;
                }
                case WEST: {
                    entity.field_70159_w = -speed;
                    entity.field_70181_x = motionY;
                    entity.field_70179_y = 0.0;
                    break;
                }
                case EAST: {
                    entity.field_70159_w = speed;
                    entity.field_70181_x = motionY;
                    entity.field_70179_y = 0.0;
                    break;
                }
            }
            if (!(entity instanceof EntityPlayer)) {
                continue;
            }
            Utils.setPlayerSpeedFromServer((EntityPlayer)entity, entity.field_70159_w, entity.field_70181_x, entity.field_70179_y);
        }
        if (rawDrain > 0.0) {
            WorldDemonWillHandler.drainWill(world, pos, EnumDemonWillType.DEFAULT, rawDrain, true);
        }
        if (vengefulDrain > 0.0) {
            WorldDemonWillHandler.drainWill(world, pos, EnumDemonWillType.VENGEFUL, vengefulDrain, true);
        }
        if (destructiveDrain > 0.0) {
            WorldDemonWillHandler.drainWill(world, pos, EnumDemonWillType.DESTRUCTIVE, destructiveDrain, true);
        }
    }
    
    @Override
    public int getRefreshTime() {
        return 1;
    }
    
    @Override
    public int getRefreshCost() {
        return 5;
    }
    
    @Override
    public void gatherComponents(final Consumer<RitualComponent> components) {
        this.addRune(components, 0, 0, -2, EnumRuneType.DUSK);
        this.addRune(components, 1, 0, -1, EnumRuneType.AIR);
        this.addRune(components, -1, 0, -1, EnumRuneType.AIR);
        for (int i = 0; i < 3; ++i) {
            this.addRune(components, 2, 0, i, EnumRuneType.AIR);
            this.addRune(components, -2, 0, i, EnumRuneType.AIR);
        }
    }
    
    @Override
    public Ritual getNewCopy() {
        return new RitualSpeed();
    }
    
    @Override
    public ITextComponent[] provideInformationOfRitualToPlayer(final EntityPlayer player) {
        return new ITextComponent[] { (ITextComponent)new TextComponentTranslation(this.getTranslationKey() + ".info", new Object[0]), (ITextComponent)new TextComponentTranslation(this.getTranslationKey() + ".default.info", new Object[0]), (ITextComponent)new TextComponentTranslation(this.getTranslationKey() + ".corrosive.info", new Object[0]), (ITextComponent)new TextComponentTranslation(this.getTranslationKey() + ".steadfast.info", new Object[0]), (ITextComponent)new TextComponentTranslation(this.getTranslationKey() + ".destructive.info", new Object[0]), (ITextComponent)new TextComponentTranslation(this.getTranslationKey() + ".vengeful.info", new Object[0]) };
    }
    
    public double getVerticalSpeedForWill(final double rawWill) {
        return 1.2 + rawWill / 200.0;
    }
    
    public double getHorizontalSpeedForWill(final double rawWill) {
        return 3.0 + rawWill / 40.0;
    }
}
