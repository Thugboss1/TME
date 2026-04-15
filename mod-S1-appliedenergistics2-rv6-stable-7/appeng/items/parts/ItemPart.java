// 
// Decompiled by Procyon v0.6.0
// 

package appeng.items.parts;

import com.google.common.collect.UnmodifiableIterator;
import net.minecraftforge.oredict.OreDictionary;
import com.google.common.collect.ImmutableSet;
import appeng.core.localization.GuiText;
import java.util.Set;
import javax.annotation.Nullable;
import java.lang.reflect.InvocationTargetException;
import appeng.api.parts.IPart;
import java.util.List;
import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemStack;
import appeng.api.AEApi;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Iterator;
import net.minecraft.item.Item;
import appeng.core.features.ActivityState;
import appeng.api.util.AEColor;
import javax.annotation.Nonnull;
import com.google.common.base.Preconditions;
import appeng.core.features.ItemStackSrc;
import java.util.HashMap;
import java.util.Map;
import java.util.Comparator;
import appeng.api.implementations.items.IItemGroup;
import appeng.api.parts.IPartItem;
import appeng.items.AEBaseItem;

public final class ItemPart extends AEBaseItem implements IPartItem, IItemGroup
{
    private static final int INITIAL_REGISTERED_CAPACITY;
    private static final Comparator<Map.Entry<Integer, PartTypeWithVariant>> REGISTERED_COMPARATOR;
    public static ItemPart instance;
    private final Map<Integer, PartTypeWithVariant> registered;
    
    public ItemPart() {
        this.registered = new HashMap<Integer, PartTypeWithVariant>(ItemPart.INITIAL_REGISTERED_CAPACITY);
        this.func_77627_a(true);
        ItemPart.instance = this;
    }
    
    @Nonnull
    public final ItemStackSrc createPart(final PartType mat) {
        Preconditions.checkNotNull((Object)mat);
        return this.createPart(mat, 0);
    }
    
    @Nonnull
    public ItemStackSrc createPart(final PartType mat, final AEColor color) {
        Preconditions.checkNotNull((Object)mat);
        Preconditions.checkNotNull((Object)color);
        final int varID = color.ordinal();
        return this.createPart(mat, varID);
    }
    
    @Nonnull
    private ItemStackSrc createPart(final PartType mat, final int varID) {
        assert mat != null;
        assert varID >= 0;
        for (final PartTypeWithVariant p : this.registered.values()) {
            if (p.part == mat && p.variant == varID) {
                throw new IllegalStateException("Cannot create the same material twice...");
            }
        }
        final boolean enabled = mat.isEnabled();
        final int partDamage = mat.getBaseDamage() + varID;
        final ActivityState state = ActivityState.from(enabled);
        final ItemStackSrc output = new ItemStackSrc(this, partDamage, state);
        final PartTypeWithVariant pti = new PartTypeWithVariant(mat, varID);
        this.processMetaOverlap(enabled, partDamage, mat, pti);
        return output;
    }
    
    private void processMetaOverlap(final boolean enabled, final int partDamage, final PartType mat, final PartTypeWithVariant pti) {
        assert partDamage >= 0;
        assert mat != null;
        assert pti != null;
        final PartTypeWithVariant registeredPartType = this.registered.get(partDamage);
        if (registeredPartType != null) {
            throw new IllegalStateException("Meta Overlap detected with type " + mat + " and damage " + partDamage + ". Found " + registeredPartType + " there already.");
        }
        if (enabled) {
            this.registered.put(partDamage, pti);
        }
    }
    
    public int getDamageByType(final PartType t) {
        Preconditions.checkNotNull((Object)t);
        for (final Map.Entry<Integer, PartTypeWithVariant> pt : this.registered.entrySet()) {
            if (pt.getValue().part == t) {
                return pt.getKey();
            }
        }
        return -1;
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World w, final BlockPos pos, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (this.getTypeByStack(player.func_184586_b(hand)) == PartType.INVALID_TYPE) {
            return EnumActionResult.FAIL;
        }
        return AEApi.instance().partHelper().placeBus(player.func_184586_b(hand), pos, side, player, hand, w);
    }
    
    public String func_77667_c(final ItemStack is) {
        Preconditions.checkNotNull((Object)is);
        return "item.appliedenergistics2.multi_part." + this.getTypeByStack(is).getUnlocalizedName().toLowerCase();
    }
    
    public String func_77653_i(final ItemStack is) {
        final PartType pt = this.getTypeByStack(is);
        if (pt.isCable()) {
            final AEColor[] variants = AEColor.values();
            final int itemDamage = is.func_77952_i();
            final PartTypeWithVariant registeredPartType = this.registered.get(itemDamage);
            if (registeredPartType != null) {
                return super.func_77653_i(is) + " - " + variants[registeredPartType.variant].toString();
            }
        }
        if (pt.getExtraName() != null) {
            return super.func_77653_i(is) + " - " + pt.getExtraName().getLocal();
        }
        return super.func_77653_i(is);
    }
    
    @Override
    protected void getCheckedSubItems(final CreativeTabs creativeTab, final NonNullList<ItemStack> itemStacks) {
        final List<Map.Entry<Integer, PartTypeWithVariant>> types = new ArrayList<Map.Entry<Integer, PartTypeWithVariant>>(this.registered.entrySet());
        Collections.sort(types, ItemPart.REGISTERED_COMPARATOR);
        for (final Map.Entry<Integer, PartTypeWithVariant> part : types) {
            itemStacks.add((Object)new ItemStack((Item)this, 1, (int)part.getKey()));
        }
    }
    
    @Nonnull
    public PartType getTypeByStack(final ItemStack is) {
        Preconditions.checkNotNull((Object)is);
        final PartTypeWithVariant pt = this.registered.get(is.func_77952_i());
        if (pt != null) {
            return pt.part;
        }
        return PartType.INVALID_TYPE;
    }
    
    @Nullable
    @Override
    public IPart createPartFromItemStack(final ItemStack is) {
        final PartType type = this.getTypeByStack(is);
        final Class<? extends IPart> part = type.getPart();
        if (part == null) {
            return null;
        }
        try {
            if (type.getConstructor() == null) {
                type.setConstructor(part.getConstructor(ItemStack.class));
            }
            return (IPart)type.getConstructor().newInstance(is);
        }
        catch (final InstantiationException e) {
            throw new IllegalStateException("Unable to construct IBusPart from IBusItem : " + part.getName() + " ; Possibly didn't have correct constructor( ItemStack )", e);
        }
        catch (final IllegalAccessException e2) {
            throw new IllegalStateException("Unable to construct IBusPart from IBusItem : " + part.getName() + " ; Possibly didn't have correct constructor( ItemStack )", e2);
        }
        catch (final InvocationTargetException e3) {
            throw new IllegalStateException("Unable to construct IBusPart from IBusItem : " + part.getName() + " ; Possibly didn't have correct constructor( ItemStack )", e3);
        }
        catch (final NoSuchMethodException e4) {
            throw new IllegalStateException("Unable to construct IBusPart from IBusItem : " + part.getName() + " ; Possibly didn't have correct constructor( ItemStack )", e4);
        }
    }
    
    public int variantOf(final int itemDamage) {
        final PartTypeWithVariant registeredPartType = this.registered.get(itemDamage);
        if (registeredPartType != null) {
            return registeredPartType.variant;
        }
        return 0;
    }
    
    @Nullable
    @Override
    public String getUnlocalizedGroupName(final Set<ItemStack> others, final ItemStack is) {
        boolean importBus = false;
        boolean importBusFluids = false;
        boolean exportBus = false;
        boolean exportBusFluids = false;
        boolean group = false;
        final PartType u = this.getTypeByStack(is);
        for (final ItemStack stack : others) {
            if (stack.func_77973_b() == this) {
                final PartType pt = this.getTypeByStack(stack);
                switch (pt) {
                    case IMPORT_BUS: {
                        importBus = true;
                        if (u == pt) {
                            group = true;
                            continue;
                        }
                        continue;
                    }
                    case FLUID_IMPORT_BUS: {
                        importBusFluids = true;
                        if (u == pt) {
                            group = true;
                            continue;
                        }
                        continue;
                    }
                    case EXPORT_BUS: {
                        exportBus = true;
                        if (u == pt) {
                            group = true;
                            continue;
                        }
                        continue;
                    }
                    case FLUID_EXPORT_BUS: {
                        exportBusFluids = true;
                        if (u == pt) {
                            group = true;
                            continue;
                        }
                        continue;
                    }
                }
            }
        }
        if (group && importBus && exportBus && (u == PartType.IMPORT_BUS || u == PartType.EXPORT_BUS)) {
            return GuiText.IOBuses.getUnlocalized();
        }
        if (group && importBusFluids && exportBusFluids && (u == PartType.FLUID_IMPORT_BUS || u == PartType.FLUID_EXPORT_BUS)) {
            return GuiText.IOBusesFluids.getUnlocalized();
        }
        return null;
    }
    
    public void registerOreDicts() {
        for (final PartTypeWithVariant mt : ImmutableSet.copyOf((Collection)this.registered.values())) {
            if (mt.part.getOreName() != null) {
                final String[] split;
                final String[] names = split = mt.part.getOreName().split(",");
                for (final String name : split) {
                    OreDictionary.registerOre(name, new ItemStack((Item)this, 1, mt.part.getBaseDamage() + mt.variant));
                }
            }
        }
    }
    
    static {
        INITIAL_REGISTERED_CAPACITY = PartType.values().length;
        REGISTERED_COMPARATOR = new RegisteredComparator();
    }
    
    private static final class PartTypeWithVariant
    {
        private final PartType part;
        private final int variant;
        
        private PartTypeWithVariant(final PartType part, final int variant) {
            assert part != null;
            assert variant >= 0;
            this.part = part;
            this.variant = variant;
        }
        
        @Override
        public String toString() {
            return "PartTypeWithVariant{part=" + this.part + ", variant=" + this.variant + '}';
        }
    }
    
    private static final class RegisteredComparator implements Comparator<Map.Entry<Integer, PartTypeWithVariant>>
    {
        @Override
        public int compare(final Map.Entry<Integer, PartTypeWithVariant> o1, final Map.Entry<Integer, PartTypeWithVariant> o2) {
            final String string1 = o1.getValue().part.name();
            final String string2 = o2.getValue().part.name();
            final int comparedString = string1.compareTo(string2);
            if (comparedString == 0) {
                return Integer.compare(o1.getKey(), o2.getKey());
            }
            return comparedString;
        }
    }
}
