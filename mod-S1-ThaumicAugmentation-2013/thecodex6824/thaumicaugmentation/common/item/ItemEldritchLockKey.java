// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.item;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import thecodex6824.thaumicaugmentation.api.TAMaterials;
import net.minecraftforge.common.IRarity;
import javax.annotation.Nullable;
import net.minecraft.entity.item.EntityItem;
import thecodex6824.thaumicaugmentation.common.entity.EntityItemIndestructible;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import thecodex6824.thaumicaugmentation.common.item.prefab.ItemTABase;

public class ItemEldritchLockKey extends ItemTABase
{
    public ItemEldritchLockKey() {
        super(new String[] { "labyrinth", "prison", "library", "boss" });
        this.func_77625_d(1);
        this.func_77627_a(true);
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
    
    public IRarity getForgeRarity(final ItemStack stack) {
        return TAMaterials.RARITY_ELDRITCH;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        tooltip.add(new TextComponentTranslation("thaumicaugmentation.text.eldritch_lock_key_lore", new Object[0]).func_150255_a(new Style().func_150217_b(Boolean.valueOf(true)).func_150238_a(TextFormatting.DARK_PURPLE)).func_150254_d());
    }
}
