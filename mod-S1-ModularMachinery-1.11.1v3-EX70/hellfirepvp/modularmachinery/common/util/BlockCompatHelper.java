// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.util;

import hellfirepvp.modularmachinery.common.base.Mods;
import com.google.common.collect.Iterables;
import java.util.Collection;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.Tuple;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.common.Optional;
import javax.annotation.Nonnull;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.block.state.IBlockState;
import java.lang.reflect.Field;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.properties.IProperty;
import java.lang.reflect.Method;
import net.minecraft.util.ResourceLocation;

public class BlockCompatHelper
{
    private static final ResourceLocation ic2TileBlock;
    private static final Method getITeBlockIc2;
    private static final Method getTeClassIc2;
    private static final Method getTeBlockState;
    private static final Method getITEgetSupportedFacings;
    private static final Method getTEBlockId;
    private static final Method getITeBlockIc2Class;
    private static final IProperty<EnumFacing> facingPropertyField;
    private static final Field teBlockItemField;
    
    @Nonnull
    @Optional.Method(modid = "ic2")
    public static ItemStack tryGetIC2MachineStack(final IBlockState state, final Object tile) {
        try {
            final Object tileITBlock = BlockCompatHelper.getITeBlockIc2Class.invoke(null, tile.getClass());
            final int id = (int)BlockCompatHelper.getTEBlockId.invoke(tileITBlock, new Object[0]);
            if (id != -1) {
                final Item i = (Item)BlockCompatHelper.teBlockItemField.get(state.func_177230_c());
                return new ItemStack(i, 1, id);
            }
        }
        catch (final Throwable t) {}
        return ItemStack.field_190927_a;
    }
    
    @Nonnull
    public static Tuple<IBlockState, TileEntity> transformState(final IBlockState state, @Nullable final NBTTagCompound matchTag, final BlockArray.TileInstantiateContext context) {
        final ResourceLocation blockRes = state.func_177230_c().getRegistryName();
        if (BlockCompatHelper.ic2TileBlock.equals((Object)blockRes) && matchTag != null) {
            final Tuple<IBlockState, TileEntity> ret = tryRecoverTileState(state, matchTag, context);
            if (ret != null) {
                return ret;
            }
        }
        final TileEntity te = state.func_177230_c().hasTileEntity(state) ? state.func_177230_c().createTileEntity(context.getWorld(), state) : null;
        if (te != null) {
            context.apply(te);
        }
        return (Tuple<IBlockState, TileEntity>)new Tuple((Object)state, (Object)te);
    }
    
    @Optional.Method(modid = "ic2")
    private static Tuple<IBlockState, TileEntity> tryRecoverTileState(final IBlockState state, @Nonnull final NBTTagCompound matchTag, final BlockArray.TileInstantiateContext context) {
        if (BlockCompatHelper.getTeClassIc2 == null || BlockCompatHelper.getITeBlockIc2 == null || BlockCompatHelper.getTeBlockState == null || BlockCompatHelper.getITEgetSupportedFacings == null || BlockCompatHelper.facingPropertyField == null) {
            return null;
        }
        final ResourceLocation ic2TileBlock = new ResourceLocation("ic2", "te");
        if (ic2TileBlock.equals((Object)state.func_177230_c().getRegistryName()) && matchTag.func_74764_b("id")) {
            final ResourceLocation key = new ResourceLocation(matchTag.func_74779_i("id"));
            if (key.func_110624_b().equalsIgnoreCase("ic2")) {
                final String name = key.func_110623_a();
                try {
                    final Object o = BlockCompatHelper.getITeBlockIc2.invoke(null, name);
                    final Object oClazz = BlockCompatHelper.getTeClassIc2.invoke(o, new Object[0]);
                    if (oClazz instanceof Class) {
                        final TileEntity te = ((Class)oClazz).newInstance();
                        if (te != null) {
                            context.apply(te);
                            te.func_145839_a(matchTag);
                            IBlockState st = (IBlockState)BlockCompatHelper.getTeBlockState.invoke(te, new Object[0]);
                            final EnumFacing applicable = (EnumFacing)Iterables.getFirst((Iterable)BlockCompatHelper.getITEgetSupportedFacings.invoke(o, new Object[0]), (Object)EnumFacing.NORTH);
                            st = st.func_177226_a((IProperty)BlockCompatHelper.facingPropertyField, (Comparable)applicable);
                            return (Tuple<IBlockState, TileEntity>)new Tuple((Object)st, (Object)te);
                        }
                    }
                }
                catch (final Throwable tr) {
                    tr.printStackTrace();
                }
            }
        }
        return null;
    }
    
    static {
        ic2TileBlock = new ResourceLocation("ic2", "te");
        Method m = null;
        Method m2 = null;
        Method m3 = null;
        Method m4 = null;
        Method m5 = null;
        Method m6 = null;
        IProperty<EnumFacing> f = null;
        Field f2 = null;
        if (Mods.IC2.isPresent()) {
            try {
                Class c = Class.forName("ic2.core.block.TeBlockRegistry");
                m = c.getDeclaredMethod("get", String.class);
                m6 = c.getDeclaredMethod("get", Class.class);
                c = Class.forName("ic2.core.block.ITeBlock");
                m2 = c.getDeclaredMethod("getTeClass", (Class[])new Class[0]);
                m4 = c.getDeclaredMethod("getSupportedFacings", (Class[])new Class[0]);
                c = Class.forName("ic2.core.block.state.IIdProvider");
                m5 = c.getDeclaredMethod("getId", (Class[])new Class[0]);
                m5.setAccessible(true);
                c = Class.forName("ic2.core.block.TileEntityBlock");
                m3 = c.getDeclaredMethod("getBlockState", (Class[])new Class[0]);
                c = Class.forName("ic2.core.block.BlockTileEntity");
                f2 = c.getDeclaredField("item");
                f2.setAccessible(true);
                f = (IProperty<EnumFacing>)c.getDeclaredField("facingProperty").get(null);
            }
            catch (final Throwable t) {}
        }
        getITeBlockIc2 = m;
        getITeBlockIc2Class = m6;
        getTeClassIc2 = m2;
        getTeBlockState = m3;
        facingPropertyField = f;
        getITEgetSupportedFacings = m4;
        getTEBlockId = m5;
        teBlockItemField = f2;
    }
}
