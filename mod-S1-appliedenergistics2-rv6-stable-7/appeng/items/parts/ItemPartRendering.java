// 
// Decompiled by Procyon v0.6.0
// 

package appeng.items.parts;

import java.util.stream.Stream;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Iterator;
import appeng.client.render.cablebus.P2PTunnelFrequencyModel;
import net.minecraftforge.client.model.IModel;
import appeng.parts.automation.PlaneModel;
import appeng.parts.automation.PlaneConnections;
import java.util.ArrayList;
import net.minecraft.util.ResourceLocation;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Arrays;
import java.util.Collection;
import net.minecraft.client.renderer.color.IItemColor;
import appeng.client.render.StaticItemColor;
import appeng.api.util.AEColor;
import appeng.bootstrap.IItemRendering;
import appeng.core.features.registries.PartModels;
import appeng.bootstrap.ItemRenderingCustomizer;

public class ItemPartRendering extends ItemRenderingCustomizer
{
    private final PartModels partModels;
    private final ItemPart item;
    
    public ItemPartRendering(final PartModels partModels, final ItemPart item) {
        this.partModels = partModels;
        this.item = item;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void customize(final IItemRendering rendering) {
        rendering.meshDefinition(this::getItemMeshDefinition);
        rendering.color((IItemColor)new StaticItemColor(AEColor.TRANSPARENT));
        rendering.variants((Collection<ResourceLocation>)Arrays.stream(PartType.values()).filter(f -> f != PartType.INVALID_TYPE).flatMap(part -> part.getItemModels().stream()).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
        final ResourceLocation annihilationPlaneTexture = new ResourceLocation("appliedenergistics2", "items/part/annihilation_plane");
        final ResourceLocation annihilationPlaneOnTexture = new ResourceLocation("appliedenergistics2", "parts/annihilation_plane_on");
        final ResourceLocation fluidAnnihilationPlaneTexture = new ResourceLocation("appliedenergistics2", "items/part/fluid_annihilation_plane");
        final ResourceLocation fluidAnnihilationPlaneOnTexture = new ResourceLocation("appliedenergistics2", "parts/fluid_annihilation_plane_on");
        final ResourceLocation identityAnnihilationPlaneTexture = new ResourceLocation("appliedenergistics2", "items/part/identity_annihilation_plane");
        final ResourceLocation identityAnnihilationPlaneOnTexture = new ResourceLocation("appliedenergistics2", "parts/identity_annihilation_plane_on");
        final ResourceLocation formationPlaneTexture = new ResourceLocation("appliedenergistics2", "items/part/formation_plane");
        final ResourceLocation formationPlaneOnTexture = new ResourceLocation("appliedenergistics2", "parts/formation_plane_on");
        final ResourceLocation fluidFormationPlaneTexture = new ResourceLocation("appliedenergistics2", "items/part/fluid_formation_plane");
        final ResourceLocation fluidFormationPlaneOnTexture = new ResourceLocation("appliedenergistics2", "parts/fluid_formation_plane_on");
        final ResourceLocation sidesTexture = new ResourceLocation("appliedenergistics2", "parts/plane_sides");
        final ResourceLocation backTexture = new ResourceLocation("appliedenergistics2", "parts/transition_plane_back");
        final List<String> modelNames = new ArrayList<String>();
        for (final PlaneConnections connection : PlaneConnections.PERMUTATIONS) {
            PlaneModel model = new PlaneModel(annihilationPlaneTexture, sidesTexture, backTexture, connection);
            rendering.builtInModel("models/part/annihilation_plane_" + connection.getFilenameSuffix(), (IModel)model);
            modelNames.add("part/annihilation_plane_" + connection.getFilenameSuffix());
            model = new PlaneModel(annihilationPlaneOnTexture, sidesTexture, backTexture, connection);
            rendering.builtInModel("models/part/annihilation_plane_on_" + connection.getFilenameSuffix(), (IModel)model);
            modelNames.add("part/annihilation_plane_on_" + connection.getFilenameSuffix());
            model = new PlaneModel(fluidAnnihilationPlaneTexture, sidesTexture, backTexture, connection);
            rendering.builtInModel("models/part/fluid_annihilation_plane_" + connection.getFilenameSuffix(), (IModel)model);
            modelNames.add("part/fluid_annihilation_plane_" + connection.getFilenameSuffix());
            model = new PlaneModel(fluidAnnihilationPlaneOnTexture, sidesTexture, backTexture, connection);
            rendering.builtInModel("models/part/fluid_annihilation_plane_on_" + connection.getFilenameSuffix(), (IModel)model);
            modelNames.add("part/fluid_annihilation_plane_on_" + connection.getFilenameSuffix());
            model = new PlaneModel(identityAnnihilationPlaneTexture, sidesTexture, backTexture, connection);
            rendering.builtInModel("models/part/identity_annihilation_plane_" + connection.getFilenameSuffix(), (IModel)model);
            modelNames.add("part/identity_annihilation_plane_" + connection.getFilenameSuffix());
            model = new PlaneModel(identityAnnihilationPlaneOnTexture, sidesTexture, backTexture, connection);
            rendering.builtInModel("models/part/identity_annihilation_plane_on_" + connection.getFilenameSuffix(), (IModel)model);
            modelNames.add("part/identity_annihilation_plane_on_" + connection.getFilenameSuffix());
            model = new PlaneModel(formationPlaneTexture, sidesTexture, backTexture, connection);
            rendering.builtInModel("models/part/formation_plane_" + connection.getFilenameSuffix(), (IModel)model);
            modelNames.add("part/formation_plane_" + connection.getFilenameSuffix());
            model = new PlaneModel(formationPlaneOnTexture, sidesTexture, backTexture, connection);
            rendering.builtInModel("models/part/formation_plane_on_" + connection.getFilenameSuffix(), (IModel)model);
            modelNames.add("part/formation_plane_on_" + connection.getFilenameSuffix());
            model = new PlaneModel(fluidFormationPlaneTexture, sidesTexture, backTexture, connection);
            rendering.builtInModel("models/part/fluid_formation_plane_" + connection.getFilenameSuffix(), (IModel)model);
            modelNames.add("part/fluid_formation_plane_" + connection.getFilenameSuffix());
            model = new PlaneModel(fluidFormationPlaneOnTexture, sidesTexture, backTexture, connection);
            rendering.builtInModel("models/part/fluid_formation_plane_on_" + connection.getFilenameSuffix(), (IModel)model);
            modelNames.add("part/fluid_formation_plane_on_" + connection.getFilenameSuffix());
        }
        rendering.builtInModel("models/part/builtin/p2p_tunnel_frequency", (IModel)new P2PTunnelFrequencyModel());
        final List<ResourceLocation> partResourceLocs = modelNames.stream().map(name -> new ResourceLocation("appliedenergistics2", name)).collect((Collector<? super Object, ?, List<ResourceLocation>>)Collectors.toList());
        this.partModels.registerModels(partResourceLocs);
    }
    
    private ModelResourceLocation getItemMeshDefinition(final ItemStack is) {
        final PartType partType = this.item.getTypeByStack(is);
        final int variant = this.item.variantOf(is.func_77952_i());
        return partType.getItemModels().get(variant);
    }
}
