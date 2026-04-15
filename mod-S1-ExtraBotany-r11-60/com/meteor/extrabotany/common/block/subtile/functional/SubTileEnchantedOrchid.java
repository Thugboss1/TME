// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.block.subtile.functional;

import vazkii.botania.api.subtile.RadiusDescriptor;
import com.meteor.extrabotany.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import java.util.Iterator;
import vazkii.botania.common.block.ModBlocks;
import net.minecraft.init.Blocks;
import vazkii.botania.common.item.ModItems;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.item.EntityItem;
import com.meteor.extrabotany.common.core.config.ConfigHandler;
import net.minecraft.nbt.NBTTagCompound;
import vazkii.botania.api.subtile.SubTileFunctional;

public class SubTileEnchantedOrchid extends SubTileFunctional
{
    private static final int RANGE = 1;
    private static final String TAG_MANA = "consumed";
    private static final String TAG_COST = "cost";
    private static final String TAG_INGOT = "hasingot";
    int consumed;
    int shouldCost;
    boolean hasIngot;
    
    public SubTileEnchantedOrchid() {
        this.consumed = 0;
        this.shouldCost = 0;
        this.hasIngot = false;
    }
    
    public void writeToPacketNBT(final NBTTagCompound cmp) {
        super.writeToPacketNBT(cmp);
        cmp.func_74768_a("consumed", this.consumed);
        cmp.func_74768_a("cost", this.shouldCost);
        cmp.func_74757_a("hasingot", this.hasIngot);
    }
    
    public void readFromPacketNBT(final NBTTagCompound cmp) {
        super.readFromPacketNBT(cmp);
        this.consumed = cmp.func_74762_e("consumed");
        this.shouldCost = cmp.func_74762_e("cost");
        this.hasIngot = cmp.func_74767_n("hasingot");
    }
    
    public void onUpdate() {
        super.onUpdate();
        if (this.redstoneSignal > 0) {
            return;
        }
        final int posx = this.supertile.func_174877_v().func_177958_n();
        final int posy = this.supertile.func_174877_v().func_177956_o();
        final int posz = this.supertile.func_174877_v().func_177952_p();
        this.shouldCost = ConfigHandler.EO_COST;
        if (!this.hasIngot) {
            for (final EntityItem item : this.supertile.func_145831_w().func_72872_a((Class)EntityItem.class, new AxisAlignedBB(this.supertile.func_174877_v().func_177982_a(-1, -1, -1), this.supertile.func_174877_v().func_177982_a(2, 2, 2)))) {
                if (item.func_92059_d().func_77973_b() == ModItems.blackLotus && item.func_92059_d().func_190916_E() > 0) {
                    item.func_92059_d().func_190918_g(1);
                    this.hasIngot = true;
                }
            }
        }
        if (this.hasIngot && this.consumed < this.shouldCost && this.mana > ConfigHandler.EO_SPEED) {
            this.mana -= ConfigHandler.EO_SPEED;
            this.consumed += ConfigHandler.EO_SPEED;
        }
        final int r = ConfigHandler.EO_RANGE;
        if (this.consumed >= this.shouldCost) {
            for (int x = -r; x <= r; ++x) {
                for (int z = -r; z <= r; ++z) {
                    if (this.getWorld().func_180495_p(this.getPos().func_177982_a(x, -1, z)).func_177230_c() == Blocks.field_150349_c && this.hasIngot) {
                        if (!this.getWorld().field_72995_K) {
                            this.getWorld().func_175656_a(this.getPos().func_177982_a(x, -1, z), ModBlocks.enchantedSoil.func_176223_P());
                        }
                        this.hasIngot = false;
                        this.consumed = 0;
                        break;
                    }
                }
            }
        }
    }
    
    public int getColor() {
        return 4915330;
    }
    
    public int getMaxMana() {
        return 10000;
    }
    
    public LexiconEntry getEntry() {
        return LexiconData.enchantedorchid;
    }
    
    public boolean acceptsRedstone() {
        return true;
    }
    
    public RadiusDescriptor getRadius() {
        return (RadiusDescriptor)new RadiusDescriptor.Square(this.toBlockPos(), 1);
    }
}
