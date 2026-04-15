// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.tile;

import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.ResourceLocation;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.enchantment.Enchantment;
import gnu.trove.map.hash.TObjectIntHashMap;
import com.rwtema.extrautils2.tile.tesr.ITESREnchantment;

public class TileSpike extends XUTile implements ITESREnchantment<TileSpike>
{
    TObjectIntHashMap<Enchantment> enchantments;
    
    public TileSpike() {
        this.enchantments = (TObjectIntHashMap<Enchantment>)new TObjectIntHashMap();
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound compound) {
        super.func_145839_a(compound);
        this.enchantments.clear();
        final NBTTagList list = compound.func_150295_c("enchants", 10);
        for (int i = 0; i < list.func_74745_c(); ++i) {
            final NBTTagCompound compoundTagAt = list.func_150305_b(i);
            final Enchantment enchant = (Enchantment)Enchantment.field_185264_b.func_82594_a((Object)new ResourceLocation(compoundTagAt.func_74779_i("enchant")));
            if (enchant != null) {
                this.enchantments.put((Object)enchant, compoundTagAt.func_74762_e("level"));
            }
        }
    }
    
    @Nonnull
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound compound) {
        final NBTTagCompound nbtTagCompound = super.func_189515_b(compound);
        final NBTTagList list = new NBTTagList();
        this.enchantments.forEachEntry((enchantment, level) -> {
            final ResourceLocation nameForObject = (ResourceLocation)Enchantment.field_185264_b.func_177774_c((Object)enchantment);
            if (nameForObject != null) {
                final NBTTagCompound tag = new NBTTagCompound();
                tag.func_74778_a("enchant", nameForObject.toString());
                tag.func_74768_a("level", level);
                list.func_74742_a((NBTBase)tag);
            }
            return true;
        });
        nbtTagCompound.func_74782_a("enchants", (NBTBase)list);
        return nbtTagCompound;
    }
}
