// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.item;

import net.minecraft.entity.EntityLivingBase;
import crafttweaker.api.entity.IEntity;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import crafttweaker.api.item.IItemStack;
import crafttweaker.api.data.IData;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import java.util.Random;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.player.IPlayer;
import net.minecraft.nbt.NBTBase;
import crafttweaker.mc1120.data.NBTConverter;
import net.minecraft.item.ItemStack;
import crafttweaker.api.item.IMutableItemStack;

public class MCMutableItemStack extends MCItemStack implements IMutableItemStack
{
    public MCMutableItemStack(final ItemStack itemStack) {
        super(itemStack, NBTConverter.from((NBTBase)itemStack.func_77978_p(), false));
    }
    
    public MCMutableItemStack(final ItemStack itemStack, final boolean wildcardSize) {
        super(itemStack, NBTConverter.from((NBTBase)itemStack.func_77978_p(), false), wildcardSize);
    }
    
    @Override
    public void shrink(final int quality) {
        this.origin.func_190918_g(quality);
    }
    
    @Override
    public void grow(final int quality) {
        this.origin.func_190917_f(quality);
    }
    
    @Override
    public boolean attemptDamageItem(final int amount, final IPlayer player) {
        final EntityPlayer mcplayer = CraftTweakerMC.getPlayer(player);
        return this.origin.func_96631_a(amount, (mcplayer != null) ? mcplayer.field_70170_p.field_73012_v : new Random(), (EntityPlayerMP)((mcplayer instanceof EntityPlayerMP) ? mcplayer : null));
    }
    
    @Override
    public IItemStack withTag(final IData tag, final boolean matchTagExact) {
        this.matchTagExact = matchTagExact;
        this.tag = tag;
        this.origin.func_77982_d(CraftTweakerMC.getNBTCompound(tag));
        return this;
    }
    
    @Override
    public IItemStack updateTag(final IData tagUpdate, final boolean matchTagExact) {
        this.matchTagExact = matchTagExact;
        if (this.tag == null) {
            if (this.origin.func_77978_p() == null) {
                return this.withTag(tagUpdate, matchTagExact);
            }
            this.tag = NBTConverter.from((NBTBase)this.origin.func_77978_p(), false);
        }
        NBTConverter.updateMap(this.origin.func_77978_p(), tagUpdate);
        this.tag = this.tag.update(tagUpdate);
        return this;
    }
    
    @Override
    public IItemStack withEmptyTag() {
        final NBTTagCompound nbt = new NBTTagCompound();
        this.tag = NBTConverter.from((NBTBase)nbt, false);
        this.origin.func_77982_d(nbt);
        return this;
    }
    
    @Override
    public IItemStack removeTag(final String tag) {
        if (tag == null) {
            this.origin.func_77982_d((NBTTagCompound)null);
        }
        else {
            this.origin.func_77978_p().func_82580_o(tag);
        }
        this.tag = NBTConverter.from((NBTBase)this.origin.func_77978_p(), false);
        return this;
    }
    
    @Override
    public IItemStack withAmount(final int amount) {
        this.origin.func_190920_e(amount);
        return this;
    }
    
    @Override
    public IItemStack withDamage(final int damage) {
        this.origin.func_77964_b(damage);
        return this;
    }
    
    @Override
    public IItemStack withDisplayName(final String name) {
        NBTTagCompound tagComp;
        if (!this.origin.func_77942_o() || this.origin.func_77978_p() == null) {
            tagComp = new NBTTagCompound();
        }
        else {
            tagComp = this.origin.func_77978_p();
        }
        NBTTagCompound display;
        if (!tagComp.func_74764_b("display") || !(tagComp.func_74781_a("display") instanceof NBTTagCompound)) {
            display = new NBTTagCompound();
        }
        else {
            display = (NBTTagCompound)tagComp.func_74781_a("display");
        }
        display.func_74778_a("Name", name);
        tagComp.func_74782_a("display", (NBTBase)display);
        this.origin.func_77982_d(tagComp);
        return this;
    }
    
    @Override
    public IItemStack withLore(final String[] lore) {
        NBTTagCompound tagComp;
        if (!this.origin.func_77942_o() || this.origin.func_77978_p() == null) {
            tagComp = new NBTTagCompound();
        }
        else {
            tagComp = this.origin.func_77978_p();
        }
        NBTTagCompound display;
        if (!tagComp.func_74764_b("display") || !(tagComp.func_74781_a("display") instanceof NBTTagCompound)) {
            display = new NBTTagCompound();
        }
        else {
            display = (NBTTagCompound)tagComp.func_74781_a("display");
        }
        NBTTagList loreList;
        if (!display.func_74764_b("Lore") || !(display.func_74781_a("Lore") instanceof NBTTagList)) {
            loreList = new NBTTagList();
        }
        else {
            loreList = (NBTTagList)display.func_74781_a("Lore");
        }
        for (final String s : lore) {
            loreList.func_74742_a((NBTBase)new NBTTagString(s));
        }
        display.func_74782_a("Lore", (NBTBase)loreList);
        tagComp.func_74782_a("display", (NBTBase)display);
        this.origin.func_77982_d(tagComp);
        return this;
    }
    
    @Override
    public IItemStack copy() {
        return new MCItemStack(this.origin.func_77946_l());
    }
    
    @Override
    public IMutableItemStack mutable() {
        return this.origin.func_190926_b() ? null : this;
    }
    
    @Override
    public void damageItem(final int amount, final IEntity entity) {
        if (entity.getInternal() instanceof EntityLivingBase) {
            this.origin.func_77972_a(amount, (EntityLivingBase)entity.getInternal());
        }
    }
    
    @Override
    public Object getInternal() {
        return this.origin;
    }
}
