// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.minimap.render.radar;

import xaero.common.misc.Misc;
import net.minecraft.util.ResourceLocation;
import net.minecraft.entity.passive.EntityPig;
import net.minecraft.client.renderer.entity.RenderPig;
import net.minecraft.entity.passive.EntityLlama;
import net.minecraft.client.renderer.entity.RenderLlama;
import net.minecraft.entity.passive.EntityWolf;
import net.minecraft.client.renderer.entity.RenderWolf;
import net.minecraft.entity.passive.EntityOcelot;
import net.minecraft.client.renderer.entity.RenderOcelot;
import xaero.common.minimap.render.radar.custom.EntityIconCustomRenderer;
import net.minecraft.client.model.ModelSilverfish;
import net.minecraft.client.model.ModelSlime;
import net.minecraft.client.model.ModelEnderMite;
import net.minecraft.client.model.ModelWither;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.client.model.ModelLlama;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.model.ModelShulker;
import net.minecraft.client.model.ModelGhast;
import net.minecraft.client.model.ModelVillager;
import net.minecraft.client.model.ModelIllager;
import net.minecraft.client.model.ModelWolf;
import net.minecraft.client.model.ModelMagmaCube;
import net.minecraft.client.model.ModelHorse;
import net.minecraft.client.model.ModelGuardian;
import net.minecraft.client.model.ModelChicken;
import net.minecraft.client.model.ModelOcelot;
import net.minecraft.client.model.ModelDragon;
import net.minecraft.client.model.ModelSnowMan;
import net.minecraft.client.model.ModelIronGolem;
import net.minecraft.client.model.ModelSquid;
import net.minecraft.client.model.ModelRabbit;
import net.minecraft.client.model.ModelParrot;
import net.minecraft.client.model.ModelCreeper;
import net.minecraft.client.model.ModelSpider;
import net.minecraft.client.model.ModelBlaze;
import net.minecraft.client.model.ModelBat;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.entity.Render;
import java.lang.reflect.Method;

public class EntityIconDefinitions
{
    private static Method entityTextureMethod;
    static float slimeSquishBU;
    private static StringBuilder VARIANT_STRING_BUILDER;
    
    public static List<String> getMainModelPartFields(final Render<?> renderer, final ModelBase model, final Entity entity) {
        final List<String> result = new ArrayList<String>();
        if (model instanceof ModelBat) {
            final String modelClassPath = ModelBat.class.getName();
            result.add(String.format("%s;%s", modelClassPath, "batHead"));
            result.add(String.format("%s;%s", modelClassPath, "field_82895_a"));
        }
        else if (model instanceof ModelBlaze) {
            final String modelClassPath = ModelBlaze.class.getName();
            result.add(String.format("%s;%s", modelClassPath, "blazeHead"));
            result.add(String.format("%s;%s", modelClassPath, "field_78105_b"));
        }
        else if (model instanceof ModelSpider) {
            final String modelClassPath = ModelSpider.class.getName();
            result.add(String.format("%s;%s", modelClassPath, "spiderHead"));
            result.add(String.format("%s;%s", modelClassPath, "field_78209_a"));
        }
        else if (model instanceof ModelCreeper) {
            final String modelClassPath = ModelCreeper.class.getName();
            result.add(String.format("%s;%s", modelClassPath, "head"));
            result.add(String.format("%s;%s", modelClassPath, "field_78135_a"));
        }
        else if (model instanceof ModelParrot) {
            final String modelClassPath = ModelParrot.class.getName();
            result.add(String.format("%s;%s", modelClassPath, "head"));
            result.add(String.format("%s;%s", modelClassPath, "field_192768_e"));
        }
        else if (model instanceof ModelRabbit) {
            final String modelClassPath = ModelRabbit.class.getName();
            result.add(String.format("%s;%s", modelClassPath, "rabbitHead"));
            result.add(String.format("%s;%s", modelClassPath, "field_178704_h"));
        }
        else if (model instanceof ModelSquid) {
            final String modelClassPath = ModelSquid.class.getName();
            result.add(String.format("%s;%s", modelClassPath, "squidBody"));
            result.add(String.format("%s;%s", modelClassPath, "field_78202_a"));
        }
        else if (model instanceof ModelIronGolem) {
            final String modelClassPath = ModelIronGolem.class.getName();
            result.add(String.format("%s;%s", modelClassPath, "ironGolemHead"));
            result.add(String.format("%s;%s", modelClassPath, "field_78178_a"));
        }
        else if (model instanceof ModelSnowMan) {
            final String modelClassPath = ModelSnowMan.class.getName();
            result.add(String.format("%s;%s", modelClassPath, "head"));
            result.add(String.format("%s;%s", modelClassPath, "field_78195_c"));
        }
        else if (model instanceof ModelDragon) {
            final String modelClassPath = ModelDragon.class.getName();
            result.add(String.format("%s;%s", modelClassPath, "head"));
            result.add(String.format("%s;%s", modelClassPath, "field_78221_a"));
        }
        else if (model instanceof ModelOcelot) {
            final String modelClassPath = ModelOcelot.class.getName();
            result.add(String.format("%s;%s", modelClassPath, "ocelotHead"));
            result.add(String.format("%s;%s", modelClassPath, "field_78156_g"));
        }
        else if (model instanceof ModelChicken) {
            final String modelClassPath = ModelChicken.class.getName();
            result.add(String.format("%s;%s", modelClassPath, "head"));
            result.add(String.format("%s;%s", modelClassPath, "field_78142_a"));
        }
        else if (model instanceof ModelGuardian) {
            final String modelClassPath = ModelGuardian.class.getName();
            result.add(String.format("%s;%s", modelClassPath, "guardianBody"));
            result.add(String.format("%s;%s", modelClassPath, "field_178710_a"));
        }
        else if (model instanceof ModelHorse) {
            final String modelClassPath = ModelHorse.class.getName();
            result.add(String.format("%s;%s", modelClassPath, "head"));
            result.add(String.format("%s;%s", modelClassPath, "field_110709_a"));
        }
        else if (model instanceof ModelMagmaCube) {
            final String modelClassPath = ModelMagmaCube.class.getName();
            result.add(String.format("%s;%s", modelClassPath, "core"));
            result.add(String.format("%s;%s", modelClassPath, "field_78108_b"));
        }
        else if (model instanceof ModelWolf) {
            final String modelClassPath = ModelWolf.class.getName();
            result.add(String.format("%s;%s", modelClassPath, "wolfHeadMain"));
            result.add(String.format("%s;%s", modelClassPath, "field_78185_a"));
        }
        else if (model instanceof ModelIllager) {
            final String modelClassPath = ModelIllager.class.getName();
            result.add(String.format("%s;%s", modelClassPath, "head"));
            result.add(String.format("%s;%s", modelClassPath, "field_191217_a"));
        }
        else if (model instanceof ModelVillager) {
            final String modelClassPath = ModelVillager.class.getName();
            result.add(String.format("%s;%s", modelClassPath, "villagerHead"));
            result.add(String.format("%s;%s", modelClassPath, "field_78191_a"));
        }
        else if (model instanceof ModelGhast) {
            final String modelClassPath = ModelGhast.class.getName();
            result.add(String.format("%s;%s", modelClassPath, "body"));
            result.add(String.format("%s;%s", modelClassPath, "field_78128_a"));
        }
        else if (model instanceof ModelShulker) {
            final String modelClassPath = ModelShulker.class.getName();
            result.add(String.format("%s;%s", modelClassPath, "head"));
            result.add(String.format("%s;%s", modelClassPath, "field_187066_a"));
        }
        return result;
    }
    
    public static List<String> getSecondaryModelPartsFields(final Render<?> renderer, final ModelBase model, final Entity entity) {
        final List<String> result = new ArrayList<String>();
        if (model instanceof ModelRabbit) {
            final String modelClassPath = ModelRabbit.class.getName();
            result.add(String.format("%s;%s", modelClassPath, "rabbitRightEar"));
            result.add(String.format("%s;%s", modelClassPath, "field_178705_i"));
            result.add(String.format("%s;%s", modelClassPath, "rabbitLeftEar"));
            result.add(String.format("%s;%s", modelClassPath, "field_178702_j"));
            result.add(String.format("%s;%s", modelClassPath, "rabbitNose"));
            result.add(String.format("%s;%s", modelClassPath, "field_178700_l"));
        }
        else if (model instanceof ModelChicken) {
            final String modelClassPath = ModelChicken.class.getName();
            result.add(String.format("%s;%s", modelClassPath, "bill"));
            result.add(String.format("%s;%s", modelClassPath, "field_78137_g"));
            result.add(String.format("%s;%s", modelClassPath, "chin"));
            result.add(String.format("%s;%s", modelClassPath, "field_78143_h"));
        }
        else if (model instanceof ModelHorse) {
            final String modelClassPath = ModelHorse.class.getName();
            result.add(String.format("%s;%s", modelClassPath, "mane"));
            result.add(String.format("%s;%s", modelClassPath, "field_110714_j"));
            result.add(String.format("%s;%s", modelClassPath, "horseLeftEar"));
            result.add(String.format("%s;%s", modelClassPath, "field_110705_d"));
            result.add(String.format("%s;%s", modelClassPath, "horseRightEar"));
            result.add(String.format("%s;%s", modelClassPath, "field_110706_e"));
            result.add(String.format("%s;%s", modelClassPath, "muleLeftEar"));
            result.add(String.format("%s;%s", modelClassPath, "field_110703_f"));
            result.add(String.format("%s;%s", modelClassPath, "muleRightEar"));
            result.add(String.format("%s;%s", modelClassPath, "field_110704_g"));
        }
        return result;
    }
    
    public static boolean forceFieldCheck(final ModelBase entityModel) {
        return false;
    }
    
    static void customTransformation(final ModelBase em, final Entity entity, final EntityIconPrerenderer prerenderer) {
        if (em instanceof ModelBat) {
            GlStateManager.func_179152_a(0.5f, 0.5f, 0.5f);
        }
        else if (em instanceof ModelHorse) {
            GlStateManager.func_179114_b(65.0f, 1.0f, 0.0f, 0.0f);
            GlStateManager.func_179152_a(0.7f, 0.7f, 0.7f);
        }
        else if (em instanceof ModelGuardian || em instanceof ModelSquid) {
            GlStateManager.func_179152_a(0.5f, 0.5f, 0.5f);
        }
        else if (em instanceof ModelLlama) {
            GlStateManager.func_179152_a(0.5f, 0.5f, 0.5f);
        }
        else if (entity instanceof EntitySlime) {
            final EntitySlime slime = (EntitySlime)entity;
            EntityIconDefinitions.slimeSquishBU = slime.field_70811_b;
            slime.field_70811_b = 0.0f;
        }
        else if (em instanceof ModelGhast || em instanceof ModelDragon) {
            GlStateManager.func_179152_a(0.5f, 0.5f, 0.5f);
        }
        else if (em instanceof ModelWither) {
            GlStateManager.func_179152_a(0.35f, 0.35f, 0.35f);
        }
    }
    
    public static void customPostRenderTransformation(final ModelBase ModelBase, final Entity entity) {
        if (entity instanceof EntitySlime) {
            final EntitySlime slime = (EntitySlime)entity;
            slime.field_70811_b = EntityIconDefinitions.slimeSquishBU;
        }
    }
    
    static boolean fullModelIcon(final ModelBase em) {
        return em instanceof ModelEnderMite || em instanceof ModelMagmaCube || em instanceof ModelSlime || em instanceof ModelSilverfish || em instanceof ModelWither;
    }
    
    public static EntityIconCustomRenderer getCustomLayer(final Render entityRenderer, final Entity entity) {
        return null;
    }
    
    public static void buildVariantIdString(final StringBuilder stringBuilder, final Render entityRenderer, final Entity entity) {
        final ResourceLocation entityTexture = getEntityTexture(entityRenderer, entity);
        if (entityTexture == null) {
            return;
        }
        stringBuilder.append(entityTexture);
        if (entityRenderer instanceof RenderOcelot) {
            stringBuilder.append("%").append(((EntityOcelot)entity).func_70909_n());
        }
        else if (entityRenderer instanceof RenderWolf) {
            stringBuilder.append("%").append(((EntityWolf)entity).func_70909_n());
        }
        else if (entityRenderer instanceof RenderLlama) {
            final EntityLlama llama = (EntityLlama)entity;
            stringBuilder.append("%").append("false").append("%").append(llama.func_190704_dO());
        }
        else if (entityRenderer instanceof RenderPig) {
            final EntityPig pig = (EntityPig)entity;
            stringBuilder.append("%").append(pig.func_70901_n());
        }
    }
    
    public static String getVariantString(final Render entityRenderer, final Entity entity) {
        final StringBuilder stringBuilder = EntityIconDefinitions.VARIANT_STRING_BUILDER;
        stringBuilder.setLength(0);
        buildVariantIdString(stringBuilder, entityRenderer, entity);
        return stringBuilder.toString();
    }
    
    public static Object getModelRoot(final Render<?> entityRenderer, final ModelBase entityModel) {
        return entityModel;
    }
    
    public static ResourceLocation getEntityTexture(final Render entityRenderer, final Entity e) {
        return Misc.getReflectMethodValue(entityRenderer, EntityIconDefinitions.entityTextureMethod, e);
    }
    
    static {
        EntityIconDefinitions.VARIANT_STRING_BUILDER = new StringBuilder();
        EntityIconDefinitions.entityTextureMethod = Misc.getMethodReflection(Render.class, "func_110775_a", "getEntityTexture", Entity.class);
    }
}
