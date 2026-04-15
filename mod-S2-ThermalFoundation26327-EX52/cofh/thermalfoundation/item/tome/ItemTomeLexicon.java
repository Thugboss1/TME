// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.item.tome;

import cofh.core.util.helpers.RecipeHelper;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import cofh.core.render.IModelRegister;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import cofh.thermalfoundation.ThermalFoundation;
import cofh.thermalfoundation.util.LexiconManager;
import cofh.core.util.helpers.ServerHelper;
import net.minecraft.util.EnumActionResult;
import cofh.core.util.CoreUtils;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.Entity;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import cofh.core.key.KeyBindingItemMultiMode;
import cofh.core.util.helpers.StringHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import cofh.api.item.IInventoryContainerItem;

public class ItemTomeLexicon extends ItemTome implements IInventoryContainerItem
{
    public static boolean enable;
    public static ItemStack tomeLexicon;
    
    public ItemTomeLexicon() {
        this.func_77655_b("lexicon");
    }
    
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        if (StringHelper.displayShiftForDetail && !StringHelper.isShiftKeyDown()) {
            tooltip.add(StringHelper.shiftForDetails());
        }
        if (!StringHelper.isShiftKeyDown()) {
            return;
        }
        tooltip.add(StringHelper.getInfoText("info.thermalfoundation.tome.lexicon.0"));
        tooltip.add(StringHelper.localize("info.thermalfoundation.tome.lexicon.a." + (this.isEmpowered(stack) ? 1 : 0)) + "§r");
        tooltip.add(StringHelper.localizeFormat("info.thermalfoundation.tome.lexicon.b." + (this.isEmpowered(stack) ? 1 : 0), new Object[] { StringHelper.getKeyName(KeyBindingItemMultiMode.INSTANCE.getKey()) }));
        tooltip.add(StringHelper.getFlavorText("info.thermalfoundation.tome.lexicon.1"));
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (ItemTomeLexicon.enable) {
            super.func_150895_a(tab, (NonNullList)items);
        }
    }
    
    public void func_77663_a(final ItemStack stack, final World world, final Entity entity, final int slot, final boolean isSelected) {
        if (!this.isEmpowered(stack)) {
            return;
        }
        final NBTTagCompound tag = entity.getEntityData();
        tag.func_74772_a("thermalfoundation.lexicon_timer", entity.field_70170_p.func_82737_E());
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (CoreUtils.isFakePlayer((Entity)player) || hand != EnumHand.MAIN_HAND) {
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.FAIL, (Object)stack);
        }
        if (ServerHelper.isServerWorld(world) && LexiconManager.getSortedOreNames().size() > 0) {
            if (this.isEmpowered(stack)) {
                player.openGui((Object)ThermalFoundation.instance, 2, world, 0, 0, 0);
            }
            else {
                player.openGui((Object)ThermalFoundation.instance, 1, world, 0, 0, 0);
            }
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.FAIL, (Object)stack);
    }
    
    public int getSizeInventory(final ItemStack container) {
        return 3;
    }
    
    public boolean preInit() {
        ForgeRegistries.ITEMS.register(this.setRegistryName("tome_lexicon"));
        ThermalFoundation.proxy.addIModelRegister((IModelRegister)this);
        config();
        ItemTomeLexicon.tomeLexicon = new ItemStack((Item)this);
        return true;
    }
    
    public boolean initialize() {
        if (ItemTomeLexicon.enable) {
            RecipeHelper.addShapedRecipe(ItemTomeLexicon.tomeLexicon, new Object[] { " L ", "GBI", " R ", 'B', Items.field_151122_aG, 'G', "ingotGold", 'I', "ingotIron", 'L', "gemLapis", 'R', "dustRedstone" });
        }
        return true;
    }
    
    public static void config() {
        final String category = "Tome.Lexicon";
        final String comment = "If TRUE, the recipe for the Forge Lexicon is enabled. Set this to FALSE only if you know what you are doing and/or want to create needless inconvenience.";
        ItemTomeLexicon.enable = ThermalFoundation.CONFIG.getConfiguration().getBoolean("EnableRecipe", category, ItemTomeLexicon.enable, comment);
    }
    
    static {
        ItemTomeLexicon.enable = true;
    }
}
