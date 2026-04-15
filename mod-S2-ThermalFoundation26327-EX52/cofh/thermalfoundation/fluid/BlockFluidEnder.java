// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.fluid;

import net.minecraft.block.material.MaterialLiquid;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import cofh.thermalfoundation.init.TFFluids;
import net.minecraft.world.IBlockAccess;
import net.minecraft.init.SoundEvents;
import cofh.core.util.CoreUtils;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.entity.item.EntityItem;
import cofh.core.util.helpers.ServerHelper;
import net.minecraft.entity.Entity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import cofh.thermalfoundation.ThermalFoundation;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.block.material.Material;
import cofh.core.fluid.BlockFluidCore;

public class BlockFluidEnder extends BlockFluidCore
{
    public static final int LEVELS = 4;
    public static final Material materialFluidEnder;
    private static boolean effect;
    
    public BlockFluidEnder(final Fluid fluid) {
        super(fluid, BlockFluidEnder.materialFluidEnder, "thermalfoundation", "ender");
        this.setQuantaPerBlock(4);
        this.setTickRate(20);
        this.func_149711_c(2000.0f);
        this.func_149713_g(7);
        this.setParticleColor(0.05f, 0.2f, 0.2f);
    }
    
    public static void config() {
        final String category = "Fluid.Ender";
        final String comment = "If TRUE, Fluid Ender will randomly teleport entities on contact.";
        BlockFluidEnder.effect = ThermalFoundation.CONFIG.getConfiguration().getBoolean("Effect", category, BlockFluidEnder.effect, comment);
    }
    
    public void func_180634_a(final World world, final BlockPos pos, final IBlockState state, final Entity entity) {
        if (!BlockFluidEnder.effect || ServerHelper.isClientWorld(world)) {
            return;
        }
        if (entity instanceof EntityItem || entity instanceof EntityXPOrb) {
            return;
        }
        if (world.func_82737_E() % 8L == 0L) {
            final BlockPos randPos = pos.func_177982_a(-8 + world.field_73012_v.nextInt(17), world.field_73012_v.nextInt(8), -8 + world.field_73012_v.nextInt(17));
            if (!world.func_180495_p(randPos).func_185904_a().func_76220_a()) {
                if (entity instanceof EntityLivingBase) {
                    CoreUtils.teleportEntityTo(entity, randPos);
                }
                else {
                    entity.func_70107_b((double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p());
                    entity.func_184185_a(SoundEvents.field_187534_aX, 1.0f, 1.0f);
                }
            }
        }
    }
    
    public int getLightValue(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return TFFluids.fluidEnder.getLuminosity();
    }
    
    public boolean preInit() {
        this.setRegistryName("fluid_ender");
        ForgeRegistries.BLOCKS.register((IForgeRegistryEntry)this);
        final ItemBlock itemBlock = new ItemBlock((Block)this);
        itemBlock.setRegistryName(this.getRegistryName());
        ForgeRegistries.ITEMS.register((IForgeRegistryEntry)itemBlock);
        config();
        return true;
    }
    
    static {
        materialFluidEnder = (Material)new MaterialLiquid(MapColor.field_151651_C);
        BlockFluidEnder.effect = true;
    }
}
