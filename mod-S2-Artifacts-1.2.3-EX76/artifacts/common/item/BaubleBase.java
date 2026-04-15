// 
// Decompiled by Procyon v0.6.0
// 

package artifacts.common.item;

import baubles.api.cap.IBaublesItemHandler;
import net.minecraft.util.EnumActionResult;
import net.minecraft.entity.EntityLivingBase;
import baubles.api.BaublesApi;
import net.minecraft.util.ActionResult;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.EnumRarity;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.text.translation.I18n;
import artifacts.common.ModConfig;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;
import artifacts.Artifacts;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.SoundEvent;
import baubles.api.BaubleType;
import mcp.MethodsReturnNonnullByDefault;
import baubles.api.IBauble;
import net.minecraft.item.Item;

@MethodsReturnNonnullByDefault
public class BaubleBase extends Item implements IBauble
{
    public final BaubleType type;
    public final String name;
    protected SoundEvent equipSound;
    protected SoundEvent unequipSound;
    protected float equipPitch;
    
    public BaubleBase(final String name, final BaubleType type) {
        this.equipSound = SoundEvents.field_187716_o;
        this.unequipSound = SoundEvents.field_187716_o;
        this.equipPitch = 1.0f;
        this.setRegistryName(name);
        this.func_77655_b("artifacts." + name);
        this.func_77637_a((CreativeTabs)Artifacts.CREATIVE_TAB);
        this.func_77625_d(1);
        this.type = type;
        this.name = name;
    }
    
    public BaubleBase setEquipSound(final SoundEvent equipSound, final SoundEvent unequipSound, final float equipPitch) {
        this.equipSound = equipSound;
        this.unequipSound = unequipSound;
        this.equipPitch = equipPitch;
        return this;
    }
    
    public BaubleBase setEquipSound(final SoundEvent equipSound, final float pitch) {
        return this.setEquipSound(equipSound, equipSound, pitch);
    }
    
    public BaubleBase setEquipSound(final SoundEvent equipSound, final SoundEvent unequipSound) {
        return this.setEquipSound(equipSound, unequipSound, 1.0f);
    }
    
    public BaubleBase setEquipSound(final SoundEvent equipSound) {
        return this.setEquipSound(equipSound, equipSound, 1.0f);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        super.func_77624_a(stack, worldIn, (List)tooltip, flagIn);
        if (GuiScreen.func_146272_n() || ModConfig.client.alwaysShowTooltip) {
            tooltip.add(I18n.func_74838_a("tooltip.artifacts." + this.name + ".name"));
        }
        else {
            tooltip.add(I18n.func_74838_a("tooltip.artifacts.shiftinfo.name"));
        }
    }
    
    public void registerModel() {
        Artifacts.proxy.registerItemRenderer(this, 0, this.name);
    }
    
    public EnumRarity func_77613_e(final ItemStack par1ItemStack) {
        return EnumRarity.RARE;
    }
    
    public BaubleType getBaubleType(final ItemStack itemStack) {
        return this.type;
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, @Nonnull final EnumHand hand) {
        final IBaublesItemHandler baubles = BaublesApi.getBaublesHandler(player);
        for (int i = 0; i < baubles.getSlots(); ++i) {
            if (baubles.getStackInSlot(i).func_190926_b() && baubles.isItemValidForSlot(i, player.func_184586_b(hand), (EntityLivingBase)player)) {
                baubles.setStackInSlot(i, player.func_184586_b(hand).func_77946_l());
                if (!player.field_71075_bZ.field_75098_d) {
                    player.func_184586_b(hand).func_190920_e(0);
                }
                this.onEquipped(player.func_184586_b(hand), (EntityLivingBase)player);
                return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)player.func_184586_b(hand));
            }
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.FAIL, (Object)player.func_184586_b(hand));
    }
    
    public void onEquipped(final ItemStack itemstack, final EntityLivingBase player) {
        player.func_184185_a(this.equipSound, 0.75f, 0.95f * this.equipPitch);
    }
    
    public void onUnequipped(final ItemStack itemstack, final EntityLivingBase player) {
        player.func_184185_a(this.unequipSound, 0.75f, this.equipPitch);
    }
}
