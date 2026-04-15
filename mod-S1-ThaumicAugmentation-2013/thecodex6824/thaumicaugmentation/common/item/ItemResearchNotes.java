// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.item;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.entity.item.EntityItem;
import thecodex6824.thaumicaugmentation.common.entity.EntityItemIndestructible;
import net.minecraft.entity.Entity;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.SoundCategory;
import thaumcraft.common.lib.SoundsTC;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import thecodex6824.thaumicaugmentation.api.TAMaterials;
import net.minecraftforge.common.IRarity;
import net.minecraft.item.ItemStack;
import thaumcraft.api.items.IWarpingGear;
import thecodex6824.thaumicaugmentation.common.item.prefab.ItemTABase;

public class ItemResearchNotes extends ItemTABase implements IWarpingGear
{
    public ItemResearchNotes() {
        super(new String[] { "eldritch" });
        this.func_77625_d(1);
    }
    
    public IRarity getForgeRarity(final ItemStack stack) {
        return TAMaterials.RARITY_ELDRITCH;
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        if (!world.field_72995_K) {
            player.func_146105_b(new TextComponentTranslation("thaumicaugmentation.text.research_notes_use", new Object[0]).func_150255_a(new Style().func_150238_a(TextFormatting.DARK_PURPLE)), true);
            world.func_184133_a((EntityPlayer)null, player.func_180425_c().func_177984_a(), SoundsTC.learn, SoundCategory.PLAYERS, 0.5f, 0.4f / (ItemResearchNotes.field_77697_d.nextFloat() * 0.4f + 0.8f));
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)player.func_184586_b(hand));
        }
        return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
    }
    
    public int getWarp(final ItemStack stack, final EntityPlayer player) {
        if (stack.func_77960_j() == 0) {
            return 5;
        }
        return 0;
    }
    
    public boolean hasCustomEntity(final ItemStack stack) {
        return true;
    }
    
    @Nullable
    public Entity createEntity(final World world, final Entity location, final ItemStack stack) {
        final EntityItemIndestructible item = new EntityItemIndestructible(world, location.field_70165_t, location.field_70163_u, location.field_70161_v, stack);
        item.func_174869_p();
        item.func_174873_u();
        item.field_70159_w = location.field_70159_w;
        item.field_70181_x = location.field_70181_x;
        item.field_70179_y = location.field_70179_y;
        if (location instanceof EntityItem) {
            item.func_145799_b(((EntityItem)location).func_145800_j());
            item.func_145797_a(((EntityItem)location).func_145798_i());
        }
        return (Entity)item;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        final int meta = Math.min(this.subItemNames.length, stack.func_77960_j());
        tooltip.add(new TextComponentTranslation("thaumicaugmentation.text.research_notes_" + this.subItemNames[meta], new Object[0]).func_150255_a(new Style().func_150217_b(Boolean.valueOf(true)).func_150238_a(TextFormatting.DARK_PURPLE)).func_150254_d());
    }
}
