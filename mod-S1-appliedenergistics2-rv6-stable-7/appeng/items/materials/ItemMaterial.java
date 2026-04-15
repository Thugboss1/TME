// 
// Decompiled by Procyon v0.6.0
// 

package appeng.items.materials;

import java.util.regex.Matcher;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.Entity;
import appeng.util.InventoryAdaptor;
import appeng.api.parts.SelectedPart;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.tileentity.TileEntity;
import appeng.util.inv.AdaptorItemHandler;
import appeng.api.implementations.tiles.ISegmentedInventory;
import appeng.api.implementations.IUpgradeableHost;
import net.minecraft.util.math.Vec3d;
import appeng.api.parts.IPartHost;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Arrays;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import com.google.common.collect.UnmodifiableIterator;
import net.minecraftforge.oredict.OreDictionary;
import com.google.common.collect.ImmutableSet;
import net.minecraft.item.Item;
import appeng.core.features.MaterialStackSrc;
import appeng.core.AEConfig;
import appeng.core.features.AEFeature;
import com.google.common.base.Preconditions;
import appeng.core.features.IStackSrc;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Iterator;
import appeng.api.config.Upgrades;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Collection;
import java.util.Comparator;
import java.util.Collections;
import java.util.regex.Pattern;
import appeng.api.implementations.items.IItemGroup;
import java.util.ArrayList;
import appeng.util.Platform;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import java.util.HashMap;
import java.util.Map;
import appeng.api.implementations.items.IUpgradeModule;
import appeng.api.implementations.items.IStorageComponent;
import appeng.items.AEBaseItem;

public final class ItemMaterial extends AEBaseItem implements IStorageComponent, IUpgradeModule
{
    public static ItemMaterial instance;
    private static final int KILO_SCALAR = 1024;
    private final Map<Integer, MaterialType> dmgToMaterial;
    
    public ItemMaterial() {
        this.dmgToMaterial = new HashMap<Integer, MaterialType>();
        this.func_77627_a(true);
        ItemMaterial.instance = this;
    }
    
    @SideOnly(Side.CLIENT)
    public void addCheckedInformation(final ItemStack stack, final World world, final List<String> lines, final ITooltipFlag advancedTooltips) {
        super.addCheckedInformation(stack, world, lines, advancedTooltips);
        final MaterialType mt = this.getTypeByStack(stack);
        if (mt == null) {
            return;
        }
        if (mt == MaterialType.NAME_PRESS) {
            final NBTTagCompound c = Platform.openNbtData(stack);
            lines.add(c.func_74779_i("InscribeName"));
        }
        final Upgrades u = this.getType(stack);
        if (u != null) {
            final List<String> textList = new ArrayList<String>();
            for (final Map.Entry<ItemStack, Integer> j : u.getSupported().entrySet()) {
                String name = null;
                final int limit = j.getValue();
                if (j.getKey().func_77973_b() instanceof IItemGroup) {
                    final IItemGroup ig = (IItemGroup)j.getKey().func_77973_b();
                    final String str = ig.getUnlocalizedGroupName(u.getSupported().keySet(), j.getKey());
                    if (str != null) {
                        name = Platform.gui_localize(str) + ((limit > 1) ? (" (" + limit + ')') : "");
                    }
                }
                if (name == null) {
                    name = j.getKey().func_82833_r() + ((limit > 1) ? (" (" + limit + ')') : "");
                }
                if (!textList.contains(name)) {
                    textList.add(name);
                }
            }
            final Pattern p = Pattern.compile("(\\d+)[^\\d]");
            final SlightlyBetterSort s = new SlightlyBetterSort(p);
            Collections.sort(textList, s);
            lines.addAll(textList);
        }
    }
    
    public MaterialType getTypeByStack(final ItemStack is) {
        final MaterialType type = this.dmgToMaterial.get(is.func_77952_i());
        return (type != null) ? type : MaterialType.INVALID_TYPE;
    }
    
    @Override
    public Upgrades getType(final ItemStack itemstack) {
        switch (this.getTypeByStack(itemstack)) {
            case CARD_CAPACITY: {
                return Upgrades.CAPACITY;
            }
            case CARD_FUZZY: {
                return Upgrades.FUZZY;
            }
            case CARD_REDSTONE: {
                return Upgrades.REDSTONE;
            }
            case CARD_SPEED: {
                return Upgrades.SPEED;
            }
            case CARD_INVERTER: {
                return Upgrades.INVERTER;
            }
            case CARD_CRAFTING: {
                return Upgrades.CRAFTING;
            }
            default: {
                return null;
            }
        }
    }
    
    public IStackSrc createMaterial(final MaterialType mat) {
        Preconditions.checkState(!mat.isRegistered(), (Object)"Cannot create the same material twice.");
        boolean enabled = true;
        for (final AEFeature f : mat.getFeature()) {
            enabled = (enabled && AEConfig.instance().isFeatureEnabled(f));
        }
        mat.setStackSrc(new MaterialStackSrc(mat, enabled));
        if (enabled) {
            mat.setItemInstance(this);
            mat.markReady();
            final int newMaterialNum = mat.getDamageValue();
            if (this.dmgToMaterial.get(newMaterialNum) != null) {
                throw new IllegalStateException("Meta Overlap detected.");
            }
            this.dmgToMaterial.put(newMaterialNum, mat);
        }
        return mat.getStackSrc();
    }
    
    public void registerOredicts() {
        for (final MaterialType mt : ImmutableSet.copyOf((Collection)this.dmgToMaterial.values())) {
            if (mt.getOreName() != null) {
                final String[] split;
                final String[] names = split = mt.getOreName().split(",");
                for (final String name : split) {
                    OreDictionary.registerOre(name, mt.stack(1));
                }
            }
        }
    }
    
    public String func_77667_c(final ItemStack is) {
        return "item.appliedenergistics2.material." + this.nameOf(is).toLowerCase();
    }
    
    @Override
    protected void getCheckedSubItems(final CreativeTabs creativeTab, final NonNullList<ItemStack> itemStacks) {
        final List<MaterialType> types = Arrays.asList(MaterialType.values());
        Collections.sort(types, (o1, o2) -> o1.name().compareTo(o2.name()));
        for (final MaterialType mat : types) {
            if (mat.getDamageValue() >= 0 && mat.isRegistered() && mat.getItemInstance() == this) {
                itemStacks.add((Object)new ItemStack((Item)this, 1, mat.getDamageValue()));
            }
        }
    }
    
    public EnumActionResult onItemUseFirst(final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EnumHand hand) {
        if (player.func_70093_af()) {
            final TileEntity te = world.func_175625_s(pos);
            IItemHandler upgrades = null;
            if (te instanceof IPartHost) {
                final SelectedPart sp = ((IPartHost)te).selectPart(new Vec3d((double)hitX, (double)hitY, (double)hitZ));
                if (sp.part instanceof IUpgradeableHost) {
                    upgrades = ((ISegmentedInventory)sp.part).getInventoryByName("upgrades");
                }
            }
            else if (te instanceof IUpgradeableHost) {
                upgrades = ((ISegmentedInventory)te).getInventoryByName("upgrades");
            }
            if (upgrades != null && !player.func_184586_b(hand).func_190926_b() && player.func_184586_b(hand).func_77973_b() instanceof IUpgradeModule) {
                final IUpgradeModule um = (IUpgradeModule)player.func_184586_b(hand).func_77973_b();
                final Upgrades u = um.getType(player.func_184586_b(hand));
                if (u != null) {
                    if (player.field_70170_p.field_72995_K) {
                        return EnumActionResult.PASS;
                    }
                    final InventoryAdaptor ad = new AdaptorItemHandler(upgrades);
                    player.func_184611_a(hand, ad.addItems(player.func_184586_b(hand)));
                    return EnumActionResult.SUCCESS;
                }
            }
        }
        return super.onItemUseFirst(player, world, pos, side, hitX, hitY, hitZ, hand);
    }
    
    public boolean hasCustomEntity(final ItemStack is) {
        return this.getTypeByStack(is).hasCustomEntity();
    }
    
    public Entity createEntity(final World w, final Entity location, final ItemStack itemstack) {
        final Class<? extends Entity> droppedEntity = this.getTypeByStack(itemstack).getCustomEntityClass();
        Entity eqi;
        try {
            eqi = (Entity)droppedEntity.getConstructor(World.class, Double.TYPE, Double.TYPE, Double.TYPE, ItemStack.class).newInstance(w, location.field_70165_t, location.field_70163_u, location.field_70161_v, itemstack);
        }
        catch (final Throwable t) {
            throw new IllegalStateException(t);
        }
        eqi.field_70159_w = location.field_70159_w;
        eqi.field_70181_x = location.field_70181_x;
        eqi.field_70179_y = location.field_70179_y;
        if (location instanceof EntityItem && eqi instanceof EntityItem) {
            ((EntityItem)eqi).func_174869_p();
        }
        return eqi;
    }
    
    private String nameOf(final ItemStack is) {
        if (is.func_190926_b()) {
            return "null";
        }
        final MaterialType mt = this.getTypeByStack(is);
        if (mt == null) {
            return "null";
        }
        return mt.name();
    }
    
    @Override
    public int getBytes(final ItemStack is) {
        switch (this.getTypeByStack(is)) {
            case CELL1K_PART: {
                return 1024;
            }
            case CELL4K_PART: {
                return 4096;
            }
            case CELL16K_PART: {
                return 16384;
            }
            case CELL64K_PART: {
                return 65536;
            }
            default: {
                return 0;
            }
        }
    }
    
    @Override
    public boolean isStorageComponent(final ItemStack is) {
        switch (this.getTypeByStack(is)) {
            case CELL1K_PART:
            case CELL4K_PART:
            case CELL16K_PART:
            case CELL64K_PART: {
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    private static class SlightlyBetterSort implements Comparator<String>
    {
        private final Pattern pattern;
        
        public SlightlyBetterSort(final Pattern pattern) {
            this.pattern = pattern;
        }
        
        @Override
        public int compare(final String o1, final String o2) {
            try {
                final Matcher a = this.pattern.matcher(o1);
                final Matcher b = this.pattern.matcher(o2);
                if (a.find() && b.find()) {
                    final int ia = Integer.parseInt(a.group(1));
                    final int ib = Integer.parseInt(b.group(1));
                    return Integer.compare(ia, ib);
                }
            }
            catch (final Throwable t) {}
            return o1.compareTo(o2);
        }
    }
}
