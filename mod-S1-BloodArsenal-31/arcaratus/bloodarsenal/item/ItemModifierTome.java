// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.item;

import javax.annotation.Nonnull;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import joptsimple.internal.Strings;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.nbt.NBTTagCompound;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import WayofTime.bloodmagic.util.helper.TextHelper;
import arcaratus.bloodarsenal.modifier.StasisModifiable;
import arcaratus.bloodarsenal.modifier.IModifiableItem;
import arcaratus.bloodarsenal.modifier.ModifierTracker;
import arcaratus.bloodarsenal.modifier.Modifier;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Iterator;
import java.util.List;
import arcaratus.bloodarsenal.modifier.ModifierHelper;
import java.util.Map;
import arcaratus.bloodarsenal.modifier.ModifierHandler;
import java.util.Arrays;
import arcaratus.bloodarsenal.registry.ModModifiers;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import WayofTime.bloodmagic.BloodMagic;
import WayofTime.bloodmagic.client.IVariantProvider;
import net.minecraft.item.Item;

public class ItemModifierTome extends Item implements IVariantProvider
{
    public ItemModifierTome(final String name) {
        this.func_77655_b("bloodarsenal." + name);
        this.setRegistryName(name);
        this.func_77637_a(BloodMagic.TAB_TOMES);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_150895_a(final CreativeTabs creativeTab, final NonNullList<ItemStack> list) {
        if (creativeTab == BloodMagic.TAB_TOMES) {
            final List<String> blackListedTomes = Arrays.asList(ModModifiers.MODIFIER_BAD_POTION.getUniqueIdentifier(), ModModifiers.MODIFIER_BENEFICIAL_POTION.getUniqueIdentifier(), ModModifiers.MODIFIER_SIGIL.getUniqueIdentifier());
            for (final Map.Entry<String, Integer> entry : ModifierHandler.modifierMaxLevelMap.entrySet()) {
                final String key = entry.getKey();
                if (blackListedTomes.contains(key)) {
                    continue;
                }
                for (int maxLevel = entry.getValue(), i = 0; i <= maxLevel; ++i) {
                    final ItemStack stack = new ItemStack((Item)this);
                    ModifierHelper.setKey(stack, key);
                    ModifierHelper.setLevel(stack, i);
                    ModifierHelper.setReady(stack, false);
                    list.add((Object)stack);
                }
            }
        }
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        if (world.field_72995_K || hand != EnumHand.MAIN_HAND) {
            return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
        }
        final ItemStack itemStack = player.func_184586_b(hand);
        final Pair<Modifier, ModifierTracker> pair = ModifierHelper.getModifierAndTracker(itemStack);
        final Modifier modifier = (Modifier)pair.getLeft();
        final ModifierTracker tracker = (ModifierTracker)pair.getRight();
        NBTTagCompound specialNBT = null;
        if (modifier != Modifier.EMPTY_MODIFIER) {
            final ItemStack otherStack = player.func_184586_b(EnumHand.OFF_HAND);
            if (!otherStack.func_190926_b() && otherStack.func_77973_b() instanceof IModifiableItem) {
                final StasisModifiable modifiable = StasisModifiable.getModifiableFromStack(otherStack);
                if (!modifiable.canApplyModifier(modifier, tracker.getLevel()) || !modifiable.applyModifier(pair)) {
                    final String name = modifier.hasAltName() ? TextHelper.localize(modifier.getAlternateName(itemStack), new Object[0]) : TextHelper.localize(modifier.getUnlocalizedName(), new Object[0]);
                    player.func_146105_b((ITextComponent)new TextComponentString(TextHelper.localizeEffect("chat.bloodarsenal.modifier_incompatible", new Object[] { name, otherStack.func_82833_r() })), true);
                    return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.FAIL, (Object)itemStack);
                }
                final boolean hasSpecialNBT = modifier.getSpecialNBT(itemStack) != null;
                if (hasSpecialNBT) {
                    specialNBT = modifier.getSpecialNBT(itemStack);
                }
                modifier.removeSpecialNBT(otherStack);
                if (hasSpecialNBT) {
                    modifier.writeSpecialNBT(otherStack, new ItemStack(specialNBT.func_74775_l("itemStack")), tracker.getLevel());
                }
                else {
                    modifier.writeSpecialNBT(otherStack, tracker.getLevel());
                }
                modifiable.setMod(otherStack);
                final String name2 = modifier.hasAltName() ? TextHelper.localize(modifier.getAlternateName(itemStack), new Object[0]) : TextHelper.localize(modifier.getUnlocalizedName(), new Object[0]);
                player.func_146105_b((ITextComponent)new TextComponentString(TextHelper.localizeEffect("chat.bloodarsenal.modifier_added", new Object[] { name2, tracker.getLevel() + 1, otherStack.func_82833_r() })), true);
                itemStack.func_190918_g(1);
            }
        }
        return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack itemStack, final World world, final List<String> tooltip, final ITooltipFlag flag) {
        if (!itemStack.func_77942_o()) {
            return;
        }
        final Pair<Modifier, ModifierTracker> pair = ModifierHelper.getModifierAndTracker(itemStack);
        final Modifier modifier = (Modifier)pair.getLeft();
        final ModifierTracker tracker = (ModifierTracker)pair.getRight();
        if (modifier != null) {
            final String name = (modifier.hasAltName() && !Strings.isNullOrEmpty(modifier.getAlternateName(itemStack))) ? TextHelper.localize(modifier.getAlternateName(itemStack), new Object[0]) : TextHelper.localize(modifier.getUnlocalizedName(), new Object[0]);
            tooltip.add(TextHelper.localizeEffect("tooltip.bloodarsenal.modifier.level", new Object[] { name, tracker.getLevel() + 1, tracker.isReadyToUpgrade() ? "+" : "" }));
        }
    }
    
    public void gatherVariants(@Nonnull final Int2ObjectMap<String> variants) {
        variants.put(0, (Object)"type=normal");
    }
}
