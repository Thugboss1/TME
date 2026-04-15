// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.item.tool;

import com.google.common.collect.ArrayListMultimap;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import net.minecraft.inventory.EntityEquipmentSlot;
import com.google.common.collect.ImmutableSet;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import WayofTime.bloodmagic.util.helper.TextHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.item.EnumAction;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumActionResult;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import WayofTime.bloodmagic.event.BoundToolEvent;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import WayofTime.bloodmagic.core.data.Binding;
import WayofTime.bloodmagic.core.data.SoulTicket;
import WayofTime.bloodmagic.util.helper.NetworkHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import WayofTime.bloodmagic.util.Utils;
import net.minecraft.item.Item;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.state.IBlockState;
import arcaratus.bloodarsenal.BloodArsenal;
import java.util.HashMap;
import WayofTime.bloodmagic.core.RegistrarBloodMagicItems;
import net.minecraft.block.Block;
import java.util.Set;
import net.minecraft.item.ItemStack;
import java.util.Map;
import WayofTime.bloodmagic.iface.IActivatable;
import WayofTime.bloodmagic.iface.IBindable;
import net.minecraft.item.ItemTool;

public class ItemBoundTool extends ItemTool implements IBindable, IActivatable
{
    public final int chargeTime = 30;
    protected final String tooltipBase;
    private final String name;
    public Map<ItemStack, Boolean> heldDownMap;
    public Map<ItemStack, Integer> heldDownCountMap;
    
    public ItemBoundTool(final String name, final float damage, final Set<Block> effectiveBlocks) {
        super(damage, 1.0f, RegistrarBloodMagicItems.BOUND_TOOL_MATERIAL, (Set)effectiveBlocks);
        this.heldDownMap = new HashMap<ItemStack, Boolean>();
        this.heldDownCountMap = new HashMap<ItemStack, Integer>();
        this.func_77655_b("bloodarsenal.bound." + name);
        this.setRegistryName("bound_" + name);
        this.func_77637_a(BloodArsenal.TAB_BLOOD_ARSENAL);
        this.setHarvestLevel(name, 4);
        this.name = name;
        this.tooltipBase = "tooltip.bloodarsenal.bound." + name + ".";
    }
    
    public float func_150893_a(final ItemStack stack, final IBlockState state) {
        return this.getActivated(stack) ? this.field_77862_b.func_77998_b() : 1.0f;
    }
    
    public boolean shouldCauseReequipAnimation(final ItemStack oldStack, final ItemStack newStack, final boolean slotChanged) {
        return slotChanged;
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> subItems) {
        if (!this.func_194125_a(tab)) {
            return;
        }
        subItems.add((Object)Utils.setUnbreakable(new ItemStack((Item)this)));
    }
    
    public void func_77663_a(final ItemStack stack, final World world, final Entity entity, final int itemSlot, final boolean isSelected) {
        final Binding binding = this.getBinding(stack);
        if (binding == null) {
            this.setActivatedState(stack, false);
            return;
        }
        if (entity instanceof EntityPlayer && this.getActivated(stack) && isSelected && this.getBeingHeldDown(stack) && stack == ((EntityPlayer)entity).func_184607_cu()) {
            final EntityPlayer player = (EntityPlayer)entity;
            this.setHeldDownCount(stack, Math.min(player.func_184605_cv(), 30));
        }
        else if (!isSelected) {
            this.setBeingHeldDown(stack, false);
        }
        if (entity instanceof EntityPlayer && this.getActivated(stack) && world.func_82737_E() % 80L == 0L) {
            NetworkHelper.getSoulNetwork(binding).syphonAndDamage((EntityPlayer)entity, SoulTicket.item(stack, world, entity, 20));
        }
    }
    
    protected int getHeldDownCount(final ItemStack stack) {
        if (!this.heldDownCountMap.containsKey(stack)) {
            return 0;
        }
        return this.heldDownCountMap.get(stack);
    }
    
    protected void setHeldDownCount(final ItemStack stack, final int count) {
        this.heldDownCountMap.put(stack, count);
    }
    
    protected boolean getBeingHeldDown(final ItemStack stack) {
        return this.heldDownMap.containsKey(stack) && this.heldDownMap.get(stack);
    }
    
    protected void setBeingHeldDown(final ItemStack stack, final boolean heldDown) {
        this.heldDownMap.put(stack, heldDown);
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (player.func_70093_af()) {
            this.setActivatedState(stack, !this.getActivated(stack));
        }
        if (player.func_70093_af() || !this.getActivated(stack)) {
            return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
        }
        final BoundToolEvent.Charge event = new BoundToolEvent.Charge(player, stack);
        if (MinecraftForge.EVENT_BUS.post((Event)event)) {
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.FAIL, (Object)event.result);
        }
        player.func_184598_c(hand);
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
    }
    
    public void func_77615_a(final ItemStack stack, final World worldIn, final EntityLivingBase entityLiving, final int timeLeft) {
        if (entityLiving instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)entityLiving;
            if (!player.func_70093_af() && this.getActivated(stack)) {
                int i = this.func_77626_a(stack) - timeLeft;
                final BoundToolEvent.Release event = new BoundToolEvent.Release(player, stack, i);
                if (MinecraftForge.EVENT_BUS.post((Event)event)) {
                    return;
                }
                i = event.charge;
                this.onBoundRelease(stack, worldIn, player, Math.min(i, 30));
                this.setBeingHeldDown(stack, false);
            }
        }
    }
    
    protected void onBoundRelease(final ItemStack stack, final World world, final EntityPlayer player, final int charge) {
    }
    
    public ItemStack func_77654_b(final ItemStack stack, final World world, final EntityLivingBase entityLiving) {
        return stack;
    }
    
    public int func_77626_a(final ItemStack stack) {
        return 72000;
    }
    
    public EnumAction func_77661_b(final ItemStack stack) {
        return EnumAction.BOW;
    }
    
    public int func_77619_b() {
        return 50;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag flag) {
        if (TextHelper.canTranslate(this.tooltipBase + "desc")) {
            tooltip.add(TextHelper.localizeEffect(this.tooltipBase + "desc", new Object[0]));
        }
        tooltip.add(TextHelper.localize("tooltip.bloodmagic." + (this.getActivated(stack) ? "activated" : "deactivated"), new Object[0]));
        if (!stack.func_77942_o()) {
            return;
        }
        final Binding binding = this.getBinding(stack);
        if (binding != null) {
            tooltip.add(TextHelper.localizeEffect("tooltip.bloodmagic.currentOwner", new Object[] { binding.getOwnerName() }));
        }
        super.func_77624_a(stack, world, (List)tooltip, flag);
    }
    
    public Set<String> getToolClasses(final ItemStack stack) {
        return (Set<String>)ImmutableSet.of((Object)this.name);
    }
    
    public Multimap<String, AttributeModifier> func_111205_h(final EntityEquipmentSlot equipmentSlot) {
        return (Multimap<String, AttributeModifier>)ArrayListMultimap.create();
    }
    
    public boolean showDurabilityBar(final ItemStack stack) {
        return this.getActivated(stack) && this.getBeingHeldDown(stack);
    }
    
    public double getDurabilityForDisplay(final ItemStack stack) {
        return -Math.min(this.getHeldDownCount(stack), 30) / 30.0 + 1.0;
    }
    
    public String getTooltipBase() {
        return this.tooltipBase;
    }
    
    public String getName() {
        return this.name;
    }
    
    public Map<ItemStack, Boolean> getHeldDownMap() {
        return this.heldDownMap;
    }
    
    public Map<ItemStack, Integer> getHeldDownCountMap() {
        return this.heldDownCountMap;
    }
    
    public int getChargeTime() {
        return 30;
    }
}
