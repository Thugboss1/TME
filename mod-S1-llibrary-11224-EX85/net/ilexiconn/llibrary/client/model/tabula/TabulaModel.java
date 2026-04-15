// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.model.tabula;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelRenderer;
import net.ilexiconn.llibrary.client.model.tabula.container.TabulaCubeGroupContainer;
import java.util.Iterator;
import java.util.Collection;
import java.util.function.Consumer;
import net.ilexiconn.llibrary.client.model.tabula.container.TabulaCubeContainer;
import java.util.ArrayList;
import java.util.HashMap;
import net.ilexiconn.llibrary.client.model.tabula.container.TabulaModelContainer;
import net.ilexiconn.llibrary.client.model.tabula.container.TabulaAnimationContainer;
import java.util.List;
import net.ilexiconn.llibrary.client.model.tools.AdvancedModelRenderer;
import java.util.Map;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.ilexiconn.llibrary.client.model.tools.AdvancedModelBase;

@SideOnly(Side.CLIENT)
public class TabulaModel extends AdvancedModelBase
{
    protected Map<String, AdvancedModelRenderer> cubes;
    protected List<AdvancedModelRenderer> rootBoxes;
    protected ITabulaModelAnimator tabulaAnimator;
    protected Map<String, AdvancedModelRenderer> identifierMap;
    protected double[] scale;
    protected List<TabulaAnimationContainer> animationDefinitions;
    protected Map<String, TabulaAnimationContainer> animations;
    
    public TabulaModel(final TabulaModelContainer container, final ITabulaModelAnimator tabulaAnimator) {
        this.cubes = new HashMap<String, AdvancedModelRenderer>();
        this.rootBoxes = new ArrayList<AdvancedModelRenderer>();
        this.identifierMap = new HashMap<String, AdvancedModelRenderer>();
        this.animationDefinitions = new ArrayList<TabulaAnimationContainer>();
        this.animations = new HashMap<String, TabulaAnimationContainer>();
        this.field_78090_t = container.getTextureWidth();
        this.field_78089_u = container.getTextureHeight();
        this.tabulaAnimator = tabulaAnimator;
        for (final TabulaCubeContainer cube : container.getCubes()) {
            this.parseCube(cube, null);
        }
        container.getCubeGroups().forEach(this::parseCubeGroup);
        this.updateDefaultPose();
        this.scale = container.getScale();
        this.animationDefinitions.addAll(container.getAnimations());
        this.animationDefinitions.forEach(definition -> this.animations.put(definition.getName(), definition));
    }
    
    public TabulaModel(final TabulaModelContainer container) {
        this(container, null);
    }
    
    private void parseCubeGroup(final TabulaCubeGroupContainer container) {
        for (final TabulaCubeContainer cube : container.getCubes()) {
            this.parseCube(cube, null);
        }
        container.getCubeGroups().forEach(this::parseCubeGroup);
    }
    
    private void parseCube(final TabulaCubeContainer cube, final AdvancedModelRenderer parent) {
        final AdvancedModelRenderer box = this.createBox(cube);
        this.cubes.put(cube.getName(), box);
        this.identifierMap.put(cube.getIdentifier(), box);
        if (parent != null) {
            parent.func_78792_a(box);
        }
        else {
            this.rootBoxes.add(box);
        }
        for (final TabulaCubeContainer child : cube.getChildren()) {
            this.parseCube(child, box);
        }
    }
    
    private AdvancedModelRenderer createBox(final TabulaCubeContainer cube) {
        final int[] textureOffset = cube.getTextureOffset();
        final double[] position = cube.getPosition();
        final double[] rotation = cube.getRotation();
        final double[] offset = cube.getOffset();
        final int[] dimensions = cube.getDimensions();
        final AdvancedModelRenderer box = new AdvancedModelRenderer(this, cube.getName());
        box.setTextureOffset(textureOffset[0], textureOffset[1]);
        box.field_78809_i = cube.isTextureMirrorEnabled();
        box.func_78793_a((float)position[0], (float)position[1], (float)position[2]);
        box.func_78790_a((float)offset[0], (float)offset[1], (float)offset[2], dimensions[0], dimensions[1], dimensions[2], 0.0f);
        box.field_78795_f = (float)Math.toRadians(rotation[0]);
        box.field_78796_g = (float)Math.toRadians(rotation[1]);
        box.field_78808_h = (float)Math.toRadians(rotation[2]);
        box.field_78809_i = cube.isTextureMirrorEnabled();
        return box;
    }
    
    public void func_78088_a(final Entity entity, final float limbSwing, final float limbSwingAmount, final float ageInTicks, final float rotationYaw, final float rotationPitch, final float scale) {
        this.func_78087_a(limbSwing, limbSwingAmount, ageInTicks, rotationYaw, rotationPitch, scale, entity);
        GlStateManager.func_179094_E();
        GlStateManager.func_179139_a(this.scale[0], this.scale[1], this.scale[2]);
        for (final AdvancedModelRenderer box : this.rootBoxes) {
            box.func_78785_a(scale);
        }
        GlStateManager.func_179121_F();
    }
    
    public void func_78087_a(final float limbSwing, final float limbSwingAmount, final float ageInTicks, final float rotationYaw, final float rotationPitch, final float scale, final Entity entity) {
        this.resetToDefaultPose();
        if (this.tabulaAnimator != null) {
            this.tabulaAnimator.setRotationAngles(this, entity, limbSwing, limbSwingAmount, ageInTicks, rotationYaw, rotationPitch, scale);
        }
    }
    
    public AdvancedModelRenderer getCube(final String name) {
        return this.cubes.get(name);
    }
    
    public AdvancedModelRenderer getCubeByIdentifier(final String identifier) {
        return this.identifierMap.get(identifier);
    }
    
    public Map<String, AdvancedModelRenderer> getCubes() {
        return this.cubes;
    }
    
    public TabulaAnimationContainer getAnimation(final String name) {
        return this.animations.get(name);
    }
}
