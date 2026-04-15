// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.world.gen.village;

import java.util.Iterator;
import net.minecraftforge.fml.common.registry.VillagerRegistry;
import net.minecraft.world.gen.structure.template.TemplateManager;
import net.minecraft.nbt.NBTTagCompound;
import java.util.List;
import net.minecraft.world.gen.structure.StructureComponent;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;
import de.teamlapen.vampirism.api.entity.factions.IPlayableFaction;
import de.teamlapen.vampirism.api.VReference;
import de.teamlapen.vampirism.api.VampirismAPI;
import de.teamlapen.vampirism.tileentity.TileTotem;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.BlockPos;
import de.teamlapen.vampirism.core.ModBlocks;
import net.minecraft.init.Blocks;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.gen.structure.StructureVillagePieces;

public class VillagePieceTotem extends StructureVillagePieces.Village
{
    private boolean forceHunter;
    
    public VillagePieceTotem() {
        this.forceHunter = false;
    }
    
    public VillagePieceTotem(final StructureVillagePieces.Start start, final int type, final StructureBoundingBox boundingBox, final EnumFacing facing, final boolean forceHunter) {
        super(start, type);
        this.forceHunter = false;
        this.func_186164_a(facing);
        this.field_74887_e = boundingBox;
        this.forceHunter = forceHunter;
    }
    
    public boolean func_74875_a(final World worldIn, final Random randomIn, final StructureBoundingBox structureBoundingBoxIn) {
        if (this.field_143015_k < 0) {
            this.field_143015_k = this.func_74889_b(worldIn, structureBoundingBoxIn);
            if (this.field_143015_k < 0) {
                return true;
            }
            this.field_74887_e.func_78886_a(0, this.field_143015_k - this.field_74887_e.field_78894_e + 4 - 1, 0);
        }
        final IBlockState sand_path = this.func_175847_a(Blocks.field_150322_A.func_176223_P());
        final IBlockState grass_path = this.func_175847_a(Blocks.field_185774_da.func_176223_P());
        final IBlockState plank_path = this.func_175847_a(Blocks.field_150344_f.func_176223_P());
        final IBlockState cobble = this.func_175847_a(Blocks.field_150347_e.func_176223_P());
        for (int x = 0; x < 3; ++x) {
            for (int z = 0; z < 3; ++z) {
                this.func_74871_b(worldIn, x, 0, z, structureBoundingBoxIn);
                final IBlockState old = this.func_175807_a(worldIn, x, -1, z, structureBoundingBoxIn);
                if (old.func_185904_a().func_76224_d()) {
                    this.func_175811_a(worldIn, plank_path, x, -1, z, structureBoundingBoxIn);
                }
                else if (old.func_177230_c() == Blocks.field_150349_c || old.func_177230_c() == Blocks.field_150346_d) {
                    this.func_175811_a(worldIn, grass_path, x, -1, z, structureBoundingBoxIn);
                }
                else if (old.func_177230_c() == Blocks.field_150354_m) {
                    this.func_175811_a(worldIn, sand_path, x, -1, z, structureBoundingBoxIn);
                }
                this.func_175808_b(worldIn, cobble, x, -2, z, structureBoundingBoxIn);
            }
        }
        this.func_175811_a(worldIn, ModBlocks.totem_base.func_176223_P(), 1, 0, 1, structureBoundingBoxIn);
        this.func_175811_a(worldIn, ModBlocks.totem_top.func_176223_P(), 1, 1, 1, structureBoundingBoxIn);
        final BlockPos blockpos = new BlockPos(this.func_74865_a(1, 1), this.func_74862_a(1), this.func_74873_b(1, 1));
        if (structureBoundingBoxIn.func_175898_b((Vec3i)blockpos)) {
            final TileEntity t = worldIn.func_175625_s(blockpos);
            if (t instanceof TileTotem) {
                final IPlayableFaction[] factions = VampirismAPI.factionRegistry().getPlayableFactions();
                final IPlayableFaction f = factions[randomIn.nextInt(factions.length)];
                ((TileTotem)t).setDefaultFaction(this.forceHunter ? VReference.HUNTER_FACTION : f, true);
            }
        }
        return true;
    }
    
    public void func_74861_a(final StructureComponent componentIn, final List<StructureComponent> listIn, final Random rand) {
        StructureVillagePieces.func_176069_e((StructureVillagePieces.Start)componentIn, (List)listIn, rand, this.field_74887_e.field_78897_a - 1, this.field_74887_e.field_78894_e - 4, this.field_74887_e.field_78896_c, EnumFacing.WEST, this.func_74877_c());
        StructureVillagePieces.func_176069_e((StructureVillagePieces.Start)componentIn, (List)listIn, rand, this.field_74887_e.field_78893_d + 1, this.field_74887_e.field_78894_e - 4, this.field_74887_e.field_78896_c, EnumFacing.EAST, this.func_74877_c());
        StructureVillagePieces.func_176069_e((StructureVillagePieces.Start)componentIn, (List)listIn, rand, this.field_74887_e.field_78897_a, this.field_74887_e.field_78894_e - 4, this.field_74887_e.field_78896_c - 1, EnumFacing.NORTH, this.func_74877_c());
        StructureVillagePieces.func_176069_e((StructureVillagePieces.Start)componentIn, (List)listIn, rand, this.field_74887_e.field_78897_a, this.field_74887_e.field_78894_e - 4, this.field_74887_e.field_78892_f + 1, EnumFacing.SOUTH, this.func_74877_c());
    }
    
    protected void func_143011_b(final NBTTagCompound tagCompound, final TemplateManager p_143011_2_) {
        super.func_143011_b(tagCompound, p_143011_2_);
        if (tagCompound.func_74764_b("force_hunter")) {
            this.forceHunter = tagCompound.func_74767_n("force_hunter");
        }
    }
    
    protected void func_143012_a(final NBTTagCompound tagCompound) {
        super.func_143012_a(tagCompound);
        tagCompound.func_74757_a("force_hunter", this.forceHunter);
    }
    
    static /* synthetic */ boolean access$000(final StructureBoundingBox x0) {
        return func_74895_a(x0);
    }
    
    public static class CreationHandler implements VillagerRegistry.IVillageCreationHandler
    {
        public StructureVillagePieces.Village buildComponent(final StructureVillagePieces.PieceWeight villagePiece, final StructureVillagePieces.Start startPiece, final List<StructureComponent> pieces, final Random random, final int p1, final int p2, final int p3, final EnumFacing facing, final int p5) {
            final StructureBoundingBox structureBoundingBox = StructureBoundingBox.func_175897_a(p1, p2, p3, 0, 0, 0, 2, 4, 2, facing);
            boolean forceHunter = false;
            for (final StructureComponent c : pieces) {
                if (c instanceof VillagePieceTrainer) {
                    forceHunter = true;
                }
            }
            return (VillagePieceTotem.access$000(structureBoundingBox) && StructureComponent.func_74883_a((List)pieces, structureBoundingBox) == null) ? new VillagePieceTotem(startPiece, p5, structureBoundingBox, facing, forceHunter) : null;
        }
        
        public Class<?> getComponentClass() {
            return VillagePieceTotem.class;
        }
        
        public StructureVillagePieces.PieceWeight getVillagePieceWeight(final Random random, final int i) {
            return new StructureVillagePieces.PieceWeight((Class)VillagePieceTotem.class, 20, (int)((random.nextInt(2) == 1) ? 1 : 0));
        }
    }
}
