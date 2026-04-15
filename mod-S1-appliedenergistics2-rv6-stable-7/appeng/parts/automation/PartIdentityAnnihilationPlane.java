// 
// Decompiled by Procyon v0.6.0
// 

package appeng.parts.automation;

import net.minecraft.block.state.IBlockState;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import java.util.ArrayList;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraftforge.common.util.FakePlayerFactory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.WorldServer;
import appeng.api.parts.IPart;
import appeng.api.parts.IPartHost;
import appeng.api.util.AEPartLocation;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;
import appeng.items.parts.PartModels;
import appeng.api.parts.IPartModel;
import java.util.List;

public class PartIdentityAnnihilationPlane extends PartAnnihilationPlane
{
    private static final PlaneModels MODELS;
    private static final float SILK_TOUCH_FACTOR = 16.0f;
    
    @PartModels
    public static List<IPartModel> getModels() {
        return PartIdentityAnnihilationPlane.MODELS.getModels();
    }
    
    public PartIdentityAnnihilationPlane(final ItemStack is) {
        super(is);
    }
    
    @Override
    protected boolean isAnnihilationPlane(final TileEntity blockTileEntity, final AEPartLocation side) {
        if (blockTileEntity instanceof IPartHost) {
            final IPart p = ((IPartHost)blockTileEntity).getPart(side);
            return p != null && p.getClass() == this.getClass();
        }
        return false;
    }
    
    @Override
    protected float calculateEnergyUsage(final WorldServer w, final BlockPos pos, final List<ItemStack> items) {
        final float requiredEnergy = super.calculateEnergyUsage(w, pos, items);
        return requiredEnergy * 16.0f;
    }
    
    @Override
    protected List<ItemStack> obtainBlockDrops(final WorldServer w, final BlockPos pos) {
        final FakePlayer fakePlayer = FakePlayerFactory.getMinecraft(w);
        final IBlockState state = w.func_180495_p(pos);
        if (state.func_177230_c().canSilkHarvest((World)w, pos, state, (EntityPlayer)fakePlayer)) {
            final List<ItemStack> out = new ArrayList<ItemStack>(1);
            final Item item = Item.func_150898_a(state.func_177230_c());
            if (item != Items.field_190931_a) {
                int meta = 0;
                if (item.func_77614_k()) {
                    meta = state.func_177230_c().func_176201_c(state);
                }
                final ItemStack itemstack = new ItemStack(item, 1, meta);
                out.add(itemstack);
            }
            return out;
        }
        return super.obtainBlockDrops(w, pos);
    }
    
    @Override
    public IPartModel getStaticModels() {
        return PartIdentityAnnihilationPlane.MODELS.getModel(this.getConnections(), this.isPowered(), this.isActive());
    }
    
    static {
        MODELS = new PlaneModels("part/identity_annihilation_plane_", "part/identity_annihilation_plane_on_");
    }
}
