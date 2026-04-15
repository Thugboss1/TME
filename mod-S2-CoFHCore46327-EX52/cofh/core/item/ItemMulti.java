// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.item;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import java.util.Iterator;
import java.util.Collection;
import com.google.common.collect.ImmutableList;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.Item;
import cofh.core.util.helpers.ItemHelper;
import java.util.UUID;
import com.mojang.authlib.GameProfile;
import cofh.api.core.ISecurable;
import cofh.core.util.RegistrySocial;
import cofh.core.util.CoreUtils;
import cofh.core.init.CoreProps;
import cofh.core.util.helpers.SecurityHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import java.util.ArrayList;
import java.util.Map;
import cofh.core.render.IModelRegister;

public class ItemMulti extends ItemCore implements IModelRegister
{
    protected Map<Integer, ItemEntry> itemMap;
    protected ArrayList<Integer> itemList;
    public static final int CREATIVE = 32000;
    
    public ItemMulti() {
        this("cofh");
        this.func_77656_e(0);
        this.func_77627_a(true);
        this.setNoRepair();
    }
    
    public ItemMulti(final String modName) {
        super(modName);
        this.itemMap = (Map<Integer, ItemEntry>)new Int2ObjectOpenHashMap();
        this.itemList = new ArrayList<Integer>();
        this.func_77656_e(0);
        this.func_77627_a(true);
        this.setNoRepair();
    }
    
    public static boolean canPlayerAccess(final ItemStack stack, final EntityPlayer player) {
        if (!SecurityHelper.isSecure(stack)) {
            return true;
        }
        final String name = player.func_70005_c_();
        final ISecurable.AccessMode access = SecurityHelper.getAccess(stack);
        if (access.isPublic() || (CoreProps.enableOpSecureAccess && CoreUtils.isOp(name))) {
            return true;
        }
        final GameProfile profile = SecurityHelper.getOwner(stack);
        final UUID ownerID = profile.getId();
        if (SecurityHelper.isDefaultUUID(ownerID)) {
            return true;
        }
        final UUID otherID = SecurityHelper.getID(player);
        return ownerID.equals(otherID) || (access.isFriendsOnly() && RegistrySocial.playerHasAccess(name, profile));
    }
    
    public static boolean isCreative(final ItemStack stack) {
        return ItemHelper.getItemDamage(stack) == 32000;
    }
    
    public ItemStack addItem(final int number, final ItemEntry entry) {
        if (this.itemMap.containsKey(number)) {
            return ItemStack.field_190927_a;
        }
        this.itemMap.put(number, entry);
        this.itemList.add(number);
        return new ItemStack((Item)this, 1, number);
    }
    
    public ItemStack addItem(final int number, final String name, final EnumRarity rarity) {
        return this.addItem(number, new ItemEntry(name, rarity));
    }
    
    public ItemStack addItem(final int number, final String name) {
        return this.addItem(number, new ItemEntry(name));
    }
    
    public ItemStack addOreDictItem(final int number, final String name, final String oreName, final EnumRarity rarity) {
        final ItemStack stack = this.addItem(number, name, rarity);
        OreDictionary.registerOre(oreName, stack);
        return stack;
    }
    
    public ItemStack addOreDictItem(final int number, final String name, final String oreName) {
        final ItemStack stack = this.addItem(number, name);
        OreDictionary.registerOre(oreName, stack);
        return stack;
    }
    
    public ItemStack addOreDictItem(final int number, final String name, final EnumRarity rarity) {
        return this.addOreDictItem(number, name, name, rarity);
    }
    
    public ItemStack addOreDictItem(final int number, final String name) {
        return this.addOreDictItem(number, name, name);
    }
    
    public ImmutableList<ItemStack> getAllItems() {
        final ArrayList<ItemStack> items = new ArrayList<ItemStack>();
        for (final int metadata : this.itemList) {
            items.add(new ItemStack((Item)this, 1, metadata));
        }
        return (ImmutableList<ItemStack>)ImmutableList.copyOf((Collection)items);
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (this.func_194125_a(tab)) {
            for (final int metadata : this.itemList) {
                items.add((Object)new ItemStack((Item)this, 1, metadata));
            }
        }
    }
    
    public boolean func_77645_m() {
        return false;
    }
    
    public boolean func_77636_d(final ItemStack stack) {
        return CoreProps.enableEnchantEffects && stack.func_77948_v();
    }
    
    public EnumRarity func_77613_e(final ItemStack stack) {
        final int i = ItemHelper.getItemDamage(stack);
        if (!this.itemMap.containsKey(i)) {
            return EnumRarity.COMMON;
        }
        return this.itemMap.get(ItemHelper.getItemDamage(stack)).rarity;
    }
    
    public String func_77667_c(final ItemStack stack) {
        final int i = ItemHelper.getItemDamage(stack);
        if (!this.itemMap.containsKey(i)) {
            return "item.invalid";
        }
        final ItemEntry item = this.itemMap.get(i);
        return this.func_77658_a() + "." + item.name;
    }
    
    public Item func_77655_b(String name) {
        this.name = name;
        name = this.modName + "." + name;
        return super.func_77655_b(name);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        for (final Map.Entry<Integer, ItemEntry> entry : this.itemMap.entrySet()) {
            ModelLoader.setCustomModelResourceLocation((Item)this, (int)entry.getKey(), new ModelResourceLocation(this.getRegistryName(), "type=" + entry.getValue().name));
        }
    }
    
    public class ItemEntry
    {
        public String name;
        public EnumRarity rarity;
        
        ItemEntry(final String name, final EnumRarity rarity) {
            this.name = name;
            this.rarity = rarity;
        }
        
        ItemEntry(final ItemMulti this$0, final String name) {
            this(this$0, name, EnumRarity.COMMON);
        }
    }
}
