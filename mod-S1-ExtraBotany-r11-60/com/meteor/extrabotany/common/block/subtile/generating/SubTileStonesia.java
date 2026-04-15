// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.block.subtile.generating;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import net.minecraft.nbt.NBTTagCompound;
import com.meteor.extrabotany.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import vazkii.botania.api.subtile.RadiusDescriptor;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import com.meteor.extrabotany.common.core.config.ConfigHandler;
import net.minecraft.block.Block;
import java.util.Iterator;
import com.meteor.extrabotany.common.crafting.recipe.RecipeStonesia;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.Vec3i;
import java.util.List;
import java.util.Collections;
import java.util.Arrays;
import vazkii.botania.common.Botania;
import net.minecraft.util.math.BlockPos;
import com.meteor.extrabotany.api.subtile.SubTileGeneratingNature;

public class SubTileStonesia extends SubTileGeneratingNature
{
    private static final String TAG_BURN_TIME = "burnTime";
    private static final String TAG_COOLDOWN = "cooldown";
    private static final BlockPos[] OFFSETS;
    int burnTime;
    int cooldown;
    
    @Override
    public void onUpdate() {
        if (this.redstoneSignal > 0) {
            return;
        }
        super.onUpdate();
        if (this.cooldown > 0) {
            --this.cooldown;
            for (int i = 0; i < 3; ++i) {
                Botania.proxy.wispFX(this.supertile.func_174877_v().func_177958_n() + 0.5 + Math.random() * 0.2 - 0.1, this.supertile.func_174877_v().func_177956_o() + 0.5 + Math.random() * 0.2 - 0.1, this.supertile.func_174877_v().func_177952_p() + 0.5 + Math.random() * 0.2 - 0.1, 0.1f, 0.1f, 0.1f, (float)Math.random() / 6.0f, (float)(-Math.random()) / 30.0f);
            }
        }
        if (this.burnTime == 0) {
            if (this.mana < this.getMaxMana() && !this.supertile.func_145831_w().field_72995_K) {
                final List<BlockPos> offsets = Arrays.asList(SubTileStonesia.OFFSETS);
                Collections.shuffle(offsets);
                for (final BlockPos offset : offsets) {
                    final BlockPos pos = this.supertile.func_174877_v().func_177971_a((Vec3i)offset);
                    final Block block = this.supertile.func_145831_w().func_180495_p(pos).func_177230_c();
                    final int output = RecipeStonesia.getOutput(new ItemStack(block));
                    if (block != null && output != 0) {
                        if (this.cooldown == 0) {
                            this.burnTime += output;
                            this.supertile.func_145831_w().func_175698_g(pos);
                            this.cooldown = this.getCooldown();
                        }
                        this.sync();
                        this.playSound();
                        break;
                    }
                }
            }
        }
        else {
            if (this.supertile.func_145831_w().field_73012_v.nextInt(8) == 0) {
                this.doBurnParticles();
            }
            --this.burnTime;
        }
    }
    
    @Override
    public int getRate() {
        return 25;
    }
    
    @Override
    public boolean willConsume() {
        return ConfigHandler.LP_STONESIA;
    }
    
    public void doBurnParticles() {
        Botania.proxy.wispFX(this.supertile.func_174877_v().func_177958_n() + 0.55 + Math.random() * 0.2 - 0.1, this.supertile.func_174877_v().func_177956_o() + 0.55 + Math.random() * 0.2 - 0.1, this.supertile.func_174877_v().func_177952_p() + 0.5, 0.05f, 0.05f, 0.7f, (float)Math.random() / 6.0f, (float)(-Math.random()) / 60.0f);
    }
    
    public void playSound() {
        this.supertile.func_145831_w().func_184133_a((EntityPlayer)null, this.supertile.func_174877_v(), SoundEvents.field_187664_bz, SoundCategory.BLOCKS, 0.01f, 0.5f + (float)Math.random() * 0.5f);
    }
    
    public RadiusDescriptor getRadius() {
        return (RadiusDescriptor)new RadiusDescriptor.Square(this.toBlockPos(), 1);
    }
    
    public int getMaxMana() {
        return 800;
    }
    
    public int getColor() {
        return 7833753;
    }
    
    public LexiconEntry getEntry() {
        return LexiconData.stonesia;
    }
    
    @Override
    public void writeToPacketNBT(final NBTTagCompound cmp) {
        super.writeToPacketNBT(cmp);
        cmp.func_74768_a("burnTime", this.burnTime);
        cmp.func_74768_a("cooldown", this.cooldown);
    }
    
    @Override
    public void readFromPacketNBT(final NBTTagCompound cmp) {
        super.readFromPacketNBT(cmp);
        this.burnTime = cmp.func_74762_e("burnTime");
        this.cooldown = cmp.func_74762_e("cooldown");
    }
    
    public void populateDropStackNBTs(final List<ItemStack> drops) {
        super.populateDropStackNBTs((List)drops);
        int cooldown = this.cooldown;
        if (this.burnTime > 0) {
            cooldown = this.getCooldown();
        }
        if (cooldown > 0) {
            ItemNBTHelper.setInt((ItemStack)drops.get(0), "cooldown", this.getCooldown());
        }
    }
    
    public void onBlockPlacedBy(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase entity, final ItemStack stack) {
        super.onBlockPlacedBy(world, pos, state, entity, stack);
        this.cooldown = ItemNBTHelper.getInt(stack, "cooldown", 0);
    }
    
    public boolean canGeneratePassively() {
        return this.burnTime > 0;
    }
    
    public int getDelayBetweenPassiveGeneration() {
        return 1;
    }
    
    public int getValueForPassiveGeneration() {
        final int catalysis = ConfigHandler.LP_STONESIA ? (this.isEnabled() ? 2 : 0) : 0;
        return ConfigHandler.EFF_STONESIA + catalysis;
    }
    
    public int getCooldown() {
        return 40;
    }
    
    static {
        OFFSETS = new BlockPos[] { new BlockPos(0, 0, 1), new BlockPos(0, 0, -1), new BlockPos(1, 0, 0), new BlockPos(-1, 0, 0), new BlockPos(-1, 0, 1), new BlockPos(-1, 0, -1), new BlockPos(1, 0, 1), new BlockPos(1, 0, -1) };
    }
}
