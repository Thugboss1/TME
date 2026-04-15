// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.block.subtile.generating;

import vazkii.botania.api.subtile.RadiusDescriptor;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.ForgeHooks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import vazkii.botania.common.core.handler.ModSounds;
import net.minecraft.item.Item;
import vazkii.botania.common.block.ModBlocks;
import com.meteor.extrabotany.common.crafting.recipe.RecipeOmniviolet;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.item.EntityItem;
import com.meteor.extrabotany.common.core.config.ConfigHandler;
import com.meteor.extrabotany.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import vazkii.botania.api.subtile.SubTileGenerating;

public class SubTileOmniViolet extends SubTileGenerating
{
    private static final String TAG_BURN_TIME = "burnTime";
    private static final int FUEL_CAP = 32000;
    private static final int RANGE = 2;
    int burnTime;
    
    public SubTileOmniViolet() {
        this.burnTime = 0;
    }
    
    public LexiconEntry getEntry() {
        return LexiconData.omniviolet;
    }
    
    public void onUpdate() {
        if (this.redstoneSignal > 0) {
            return;
        }
        super.onUpdate();
        final float buff = ConfigHandler.LP_OMNIVIOLET ? (1.0f + this.bookCases() * 0.05f) : 1.0f;
        if (this.burnTime > 0) {
            --this.burnTime;
            this.mana += (int)(ConfigHandler.EFF_OMNIVIOLET * Math.min(7.0f, buff));
        }
        if (this.linkedCollector != null && this.burnTime == 0 && this.mana < this.getMaxMana()) {
            final int slowdown = this.getSlowdownFactor();
            for (final EntityItem item : this.supertile.func_145831_w().func_72872_a((Class)EntityItem.class, new AxisAlignedBB(this.supertile.func_174877_v().func_177982_a(-2, -2, -2), this.supertile.func_174877_v().func_177982_a(3, 3, 3)))) {
                if (item.field_70173_aa >= 59 + slowdown && !item.field_70128_L) {
                    final ItemStack stack = item.func_92059_d();
                    if (stack.func_190926_b()) {
                        continue;
                    }
                    if (stack.func_77973_b().hasContainerItem(stack)) {
                        continue;
                    }
                    final int output = RecipeOmniviolet.getOutput(stack);
                    final int burnTime = (stack.func_77973_b() == Item.func_150898_a(ModBlocks.spreader)) ? 0 : output;
                    if (burnTime > 0 && stack.func_190916_E() > 0) {
                        this.burnTime = Math.min(32000, burnTime);
                        stack.func_190918_g(1);
                        this.supertile.func_145831_w().func_184133_a((EntityPlayer)null, this.supertile.func_174877_v(), ModSounds.endoflame, SoundCategory.BLOCKS, 0.2f, 1.0f);
                        this.sync();
                        return;
                    }
                    continue;
                }
            }
        }
    }
    
    public float bookCases() {
        float temp = 0.0f;
        for (int j = -1; j <= 1; ++j) {
            for (int k = -1; k <= 1; ++k) {
                if ((j != 0 || k != 0) && this.supertile.func_145831_w().func_175623_d(new BlockPos(this.supertile.func_174877_v().func_177958_n() + k, this.supertile.func_174877_v().func_177956_o(), this.supertile.func_174877_v().func_177952_p() + j)) && this.supertile.func_145831_w().func_175623_d(new BlockPos(this.supertile.func_174877_v().func_177958_n() + k, this.supertile.func_174877_v().func_177956_o() + 1, this.supertile.func_174877_v().func_177952_p() + j))) {
                    temp += ForgeHooks.getEnchantPower(this.supertile.func_145831_w(), new BlockPos(this.supertile.func_174877_v().func_177958_n() + k * 2, this.supertile.func_174877_v().func_177956_o(), this.supertile.func_174877_v().func_177952_p() + j * 2));
                    temp += ForgeHooks.getEnchantPower(this.supertile.func_145831_w(), new BlockPos(this.supertile.func_174877_v().func_177958_n() + k * 2, this.supertile.func_174877_v().func_177956_o() + 1, this.supertile.func_174877_v().func_177952_p() + j * 2));
                    if (k != 0 && j != 0) {
                        temp += ForgeHooks.getEnchantPower(this.supertile.func_145831_w(), new BlockPos(this.supertile.func_174877_v().func_177958_n() + k * 2, this.supertile.func_174877_v().func_177956_o(), this.supertile.func_174877_v().func_177952_p() + j));
                        temp += ForgeHooks.getEnchantPower(this.supertile.func_145831_w(), new BlockPos(this.supertile.func_174877_v().func_177958_n() + k * 2, this.supertile.func_174877_v().func_177956_o() + 1, this.supertile.func_174877_v().func_177952_p() + j));
                        temp += ForgeHooks.getEnchantPower(this.supertile.func_145831_w(), new BlockPos(this.supertile.func_174877_v().func_177958_n() + k, this.supertile.func_174877_v().func_177956_o(), this.supertile.func_174877_v().func_177952_p() + j * 2));
                        temp += ForgeHooks.getEnchantPower(this.supertile.func_145831_w(), new BlockPos(this.supertile.func_174877_v().func_177958_n() + k, this.supertile.func_174877_v().func_177956_o() + 1, this.supertile.func_174877_v().func_177952_p() + j * 2));
                    }
                }
            }
        }
        return temp;
    }
    
    public int getMaxMana() {
        return 1500;
    }
    
    public int getValueForPassiveGeneration() {
        return ConfigHandler.EFF_OMNIVIOLET;
    }
    
    public int getColor() {
        return 15631086;
    }
    
    public void writeToPacketNBT(final NBTTagCompound cmp) {
        super.writeToPacketNBT(cmp);
        cmp.func_74768_a("burnTime", this.burnTime);
    }
    
    public void readFromPacketNBT(final NBTTagCompound cmp) {
        super.readFromPacketNBT(cmp);
        this.burnTime = cmp.func_74762_e("burnTime");
    }
    
    public boolean canGeneratePassively() {
        return this.burnTime > 0;
    }
    
    public int getDelayBetweenPassiveGeneration() {
        return 1;
    }
    
    public RadiusDescriptor getRadius() {
        return (RadiusDescriptor)new RadiusDescriptor.Square(this.toBlockPos(), 2);
    }
}
