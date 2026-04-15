// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.item.stasis;

import java.util.function.Consumer;
import arcaratus.bloodarsenal.client.mesh.CustomMeshDefinitionActivatable;
import net.minecraft.client.renderer.ItemMeshDefinition;
import arcaratus.bloodarsenal.modifier.IModifiable;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;
import com.google.common.collect.HashMultimap;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.EnumRarity;
import com.google.common.collect.ImmutableSet;
import java.util.Set;
import WayofTime.bloodmagic.util.helper.TextHelper;
import org.apache.commons.lang3.text.WordUtils;
import org.lwjgl.input.Keyboard;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Iterator;
import net.minecraft.util.EnumActionResult;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import WayofTime.bloodmagic.event.BoundToolEvent;
import net.minecraft.item.EnumAction;
import arcaratus.bloodarsenal.modifier.EnumModifierType;
import arcaratus.bloodarsenal.modifier.ModifierTracker;
import org.apache.commons.lang3.tuple.Pair;
import arcaratus.bloodarsenal.modifier.Modifier;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import arcaratus.bloodarsenal.registry.ModModifiers;
import WayofTime.bloodmagic.core.data.SoulTicket;
import WayofTime.bloodmagic.util.helper.NetworkHelper;
import arcaratus.bloodarsenal.modifier.StasisModifiable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import arcaratus.bloodarsenal.BloodArsenal;
import java.util.HashMap;
import arcaratus.bloodarsenal.core.RegistrarBloodArsenalItems;
import net.minecraft.item.ItemStack;
import java.util.Map;
import WayofTime.bloodmagic.client.IMeshProvider;
import arcaratus.bloodarsenal.modifier.IModifiableItem;
import WayofTime.bloodmagic.iface.IActivatable;
import WayofTime.bloodmagic.iface.IBindable;
import net.minecraft.item.ItemSword;

public class ItemStasisSword extends ItemSword implements IBindable, IActivatable, IModifiableItem, IMeshProvider
{
    protected final String tooltipBase;
    public Map<ItemStack, Boolean> heldDownMap;
    public Map<ItemStack, Integer> heldDownCountMap;
    public final int CHARGE_TIME = 30;
    public int cost;
    
    public ItemStasisSword() {
        super(RegistrarBloodArsenalItems.STASIS);
        this.heldDownMap = new HashMap<ItemStack, Boolean>();
        this.heldDownCountMap = new HashMap<ItemStack, Integer>();
        this.cost = 5;
        this.func_77655_b("bloodarsenal.stasis.sword");
        this.setRegistryName("stasis_sword");
        this.func_77637_a(BloodArsenal.TAB_BLOOD_ARSENAL);
        this.tooltipBase = "tooltip.bloodarsenal.stasis.sword.";
    }
    
    public void func_77663_a(final ItemStack itemStack, final World world, final Entity entity, final int itemSlot, final boolean isSelected) {
        if (this.getBinding(itemStack) == null) {
            this.setActivatedState(itemStack, false);
            return;
        }
        if (entity instanceof EntityPlayer && this.getActivated(itemStack) && isSelected && this.getBeingHeldDown(itemStack) && itemStack == ((EntityPlayer)entity).func_184607_cu()) {
            final EntityPlayer player = (EntityPlayer)entity;
            this.setHeldDownCount(itemStack, Math.min(player.func_184605_cv(), 30));
        }
        else if (!isSelected) {
            this.setBeingHeldDown(itemStack, false);
        }
        if (entity instanceof EntityPlayer) {
            final StasisModifiable modifiable = StasisModifiable.getModifiableFromStack(itemStack);
            if (this.getActivated(itemStack)) {
                if (this.getActivated(itemStack)) {
                    modifiable.onUpdate(itemStack, world, entity, itemSlot);
                    if (world.func_82737_E() % 80L == 0L) {
                        NetworkHelper.getSoulNetwork(this.getBinding(itemStack).getOwnerId()).syphonAndDamage((EntityPlayer)entity, SoulTicket.item(itemStack, world, entity, this.cost));
                    }
                }
            }
            else {
                modifiable.checkAndIncrementTracker(itemStack, ModModifiers.MODIFIER_SHADOW_TOOL);
            }
        }
    }
    
    public boolean func_77644_a(final ItemStack itemStack, final EntityLivingBase target, final EntityLivingBase attacker) {
        final StasisModifiable modifiable = StasisModifiable.getModifiableFromStack(itemStack);
        if (this.getActivated(itemStack)) {
            modifiable.hitEntity(itemStack, target, attacker);
        }
        else {
            modifiable.checkAndIncrementTracker(itemStack, ModModifiers.MODIFIER_SHADOW_TOOL);
        }
        return true;
    }
    
    public boolean func_179218_a(final ItemStack itemStack, final World world, final IBlockState state, final BlockPos pos, final EntityLivingBase entityLivingBase) {
        if (!world.field_72995_K) {
            final StasisModifiable modifiable = StasisModifiable.getModifiableFromStack(itemStack);
            if (this.getActivated(itemStack)) {
                if (entityLivingBase instanceof EntityPlayer) {
                    final EntityPlayer player = (EntityPlayer)entityLivingBase;
                    modifiable.onBlockDestroyed(itemStack, world, state, pos, player);
                }
            }
            else {
                modifiable.checkAndIncrementTracker(itemStack, ModModifiers.MODIFIER_SHADOW_TOOL);
            }
        }
        return true;
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack itemStack = player.func_184586_b(hand);
        if (player.func_70093_af()) {
            this.setActivatedState(itemStack, !this.getActivated(itemStack));
        }
        if (!player.func_70093_af() && this.getActivated(itemStack)) {
            final StasisModifiable modifiable = StasisModifiable.getModifiableFromStack(itemStack);
            Modifier modifier = Modifier.EMPTY_MODIFIER;
            for (final Map.Entry<String, Pair<Modifier, ModifierTracker>> entry : modifiable.getModifierMap().entrySet()) {
                if (((Modifier)entry.getValue().getLeft()).getType() == EnumModifierType.ABILITY) {
                    modifier = (Modifier)entry.getValue().getLeft();
                    break;
                }
            }
            if (modifier != Modifier.EMPTY_MODIFIER) {
                if (modifier.getAction() == EnumAction.BOW) {
                    final BoundToolEvent.Charge event = new BoundToolEvent.Charge(player, itemStack);
                    if (MinecraftForge.EVENT_BUS.post((Event)event)) {
                        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.FAIL, (Object)event.result);
                    }
                    player.func_184598_c(hand);
                    return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)itemStack);
                }
                else if (!world.field_72995_K) {
                    modifiable.onRightClick(itemStack, world, player);
                }
            }
        }
        return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
    }
    
    public void func_77615_a(final ItemStack itemStack, final World world, final EntityLivingBase entityLiving, final int timeLeft) {
        if (entityLiving instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)entityLiving;
            if (!player.func_70093_af() && this.getActivated(itemStack)) {
                int i = this.func_77626_a(itemStack) - timeLeft;
                final BoundToolEvent.Release event = new BoundToolEvent.Release(player, itemStack, i);
                if (MinecraftForge.EVENT_BUS.post((Event)event)) {
                    return;
                }
                i = event.charge;
                final StasisModifiable modifiable = StasisModifiable.getModifiableFromStack(itemStack);
                modifiable.onRelease(itemStack, world, player, i);
                this.setBeingHeldDown(itemStack, false);
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public boolean func_77636_d(final ItemStack itemStack) {
        return false;
    }
    
    public boolean shouldCauseReequipAnimation(final ItemStack oldStack, final ItemStack newStack, final boolean slotChanged) {
        return !ItemStack.func_179545_c(oldStack, newStack) || slotChanged;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack itemStack, final World world, final List<String> tooltip, final ITooltipFlag flag) {
        if (!itemStack.func_77942_o()) {
            return;
        }
        if (Keyboard.isKeyDown(42)) {
            final StasisModifiable modifiable = StasisModifiable.getModifiableFromStack(itemStack);
            for (final EnumModifierType type : EnumModifierType.values()) {
                tooltip.add(TextHelper.localize("tooltip.bloodarsenal.modifier_type." + WordUtils.swapCase(type.toString()), new Object[0]));
                for (final Pair<Modifier, ModifierTracker> entry : modifiable.getModifierMap().values()) {
                    final Modifier modifier = (Modifier)entry.getLeft();
                    final ModifierTracker tracker = (ModifierTracker)entry.getRight();
                    if (modifier != Modifier.EMPTY_MODIFIER && modifier.getType() == type) {
                        final String name = modifier.hasAltName() ? TextHelper.localize(modifier.getAlternateName(itemStack), new Object[0]) : TextHelper.localize(modifier.getUnlocalizedName(), new Object[0]);
                        tooltip.add(" -" + TextHelper.localize("tooltip.bloodarsenal.modifier.level", new Object[] { name, tracker.getLevel() + 1, tracker.isReadyToUpgrade() ? "+" : "" }));
                    }
                }
            }
        }
        else {
            tooltip.add(TextHelper.localizeEffect("tooltip.bloodarsenal.hold_shift", new Object[0]));
        }
        super.func_77624_a(itemStack, world, (List)tooltip, flag);
    }
    
    public ItemStack func_77654_b(final ItemStack itemStack, final World world, final EntityLivingBase entityLiving) {
        return itemStack;
    }
    
    public int func_77626_a(final ItemStack itemStack) {
        return 72000;
    }
    
    public EnumAction func_77661_b(final ItemStack itemStack) {
        final StasisModifiable modifiable = StasisModifiable.getModifiableFromStack(itemStack);
        Modifier modifier = Modifier.EMPTY_MODIFIER;
        for (final Pair<Modifier, ModifierTracker> entry : modifiable.getModifierMap().values()) {
            if (((Modifier)entry.getLeft()).getType() == EnumModifierType.ABILITY) {
                modifier = (Modifier)entry.getLeft();
                break;
            }
        }
        return (modifier != Modifier.EMPTY_MODIFIER) ? modifier.getAction() : EnumAction.NONE;
    }
    
    public Set<String> getToolClasses(final ItemStack itemStack) {
        return (Set<String>)ImmutableSet.of((Object)"sword");
    }
    
    public boolean showDurabilityBar(final ItemStack itemStack) {
        return this.getActivated(itemStack) && this.getBeingHeldDown(itemStack);
    }
    
    public double getDurabilityForDisplay(final ItemStack itemStack) {
        return -Math.min(this.getHeldDownCount(itemStack), 30) / 30.0 + 1.0;
    }
    
    public EnumRarity func_77613_e(final ItemStack itemStack) {
        return EnumRarity.RARE;
    }
    
    public Multimap<String, AttributeModifier> getAttributeModifiers(final EntityEquipmentSlot equipmentSlot, final ItemStack itemStack) {
        final StasisModifiable modifiable = StasisModifiable.getModifiableFromStack(itemStack);
        if (equipmentSlot != EntityEquipmentSlot.MAINHAND) {
            return (Multimap<String, AttributeModifier>)super.getAttributeModifiers(equipmentSlot, itemStack);
        }
        if (this.getActivated(itemStack)) {
            final Multimap<String, AttributeModifier> map = modifiable.getAttributeModifiers();
            map.put((Object)SharedMonsterAttributes.field_111264_e.func_111108_a(), (Object)new AttributeModifier(ItemStasisSword.field_111210_e, "Weapon modifier", 6.7, 0));
            map.put((Object)SharedMonsterAttributes.field_188790_f.func_111108_a(), (Object)new AttributeModifier(ItemStasisSword.field_185050_h, "Tool modifier", -2.5, 0));
            map.putAll((Multimap)modifiable.getAttributeModifiers());
            return map;
        }
        final Multimap<String, AttributeModifier> map = (Multimap<String, AttributeModifier>)HashMultimap.create();
        if (modifiable.hasModifier(ModModifiers.MODIFIER_SHADOW_TOOL)) {
            final int level = modifiable.getTrackerForModifier(ModModifiers.MODIFIER_SHADOW_TOOL.getUniqueIdentifier()).getLevel() + 1;
            map.put((Object)SharedMonsterAttributes.field_111264_e.func_111108_a(), (Object)new AttributeModifier(ItemStasisSword.field_111210_e, "Weapon modifier", 6.7 * level / 3.0, 0));
            map.put((Object)SharedMonsterAttributes.field_188790_f.func_111108_a(), (Object)new AttributeModifier(ItemStasisSword.field_185050_h, "Tool modifier", -2.8, 0));
        }
        else {
            map.put((Object)SharedMonsterAttributes.field_111264_e.func_111108_a(), (Object)new AttributeModifier(ItemStasisSword.field_111210_e, "Weapon modifier", 0.0, 0));
            map.put((Object)SharedMonsterAttributes.field_188790_f.func_111108_a(), (Object)new AttributeModifier(ItemStasisSword.field_185050_h, "Tool modifier", -2.8, 0));
        }
        return map;
    }
    
    @Nullable
    public ResourceLocation getCustomLocation() {
        return null;
    }
    
    public IModifiable getModifiable(final ItemStack itemStack) {
        return StasisModifiable.getModifiableFromStack(itemStack);
    }
    
    @SideOnly(Side.CLIENT)
    public ItemMeshDefinition getMeshDefinition() {
        return (ItemMeshDefinition)new CustomMeshDefinitionActivatable("stasis_sword");
    }
    
    public void gatherVariants(final Consumer<String> variants) {
        variants.accept("active=true");
        variants.accept("active=false");
    }
    
    protected int getHeldDownCount(final ItemStack itemStack) {
        if (!this.heldDownCountMap.containsKey(itemStack)) {
            return 0;
        }
        return this.heldDownCountMap.get(itemStack);
    }
    
    protected void setHeldDownCount(final ItemStack itemStack, final int count) {
        this.heldDownCountMap.put(itemStack, count);
    }
    
    protected boolean getBeingHeldDown(final ItemStack itemStack) {
        return this.heldDownMap.containsKey(itemStack) && this.heldDownMap.get(itemStack);
    }
    
    protected void setBeingHeldDown(final ItemStack itemStack, final boolean heldDown) {
        this.heldDownMap.put(itemStack, heldDown);
    }
}
