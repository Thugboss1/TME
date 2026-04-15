// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.model.tool;

import net.minecraftforge.common.model.TRSRTransformation;
import java.util.Map;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import com.google.common.collect.ImmutableMap;
import codechicken.lib.util.TransformUtils;
import codechicken.lib.render.CCModelState;

public class ToolTransforms
{
    public static final CCModelState STAFF_STATE;
    public static final CCModelState DR_SWORD_STATE;
    public static final CCModelState WY_SWORD_STATE;
    
    static {
        TRSRTransformation thirdPerson = TransformUtils.create(0.0f, 3.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.55f);
        TRSRTransformation firstPerson = TransformUtils.create(1.13f, 3.2f, 1.13f, 0.0f, -90.0f, 25.0f, 0.68f);
        ImmutableMap.Builder<ItemCameraTransforms.TransformType, TRSRTransformation> defaultItemBuilder = (ImmutableMap.Builder<ItemCameraTransforms.TransformType, TRSRTransformation>)ImmutableMap.builder();
        defaultItemBuilder.put((Object)ItemCameraTransforms.TransformType.GROUND, (Object)TransformUtils.create(1.0f, 4.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.3f));
        defaultItemBuilder.put((Object)ItemCameraTransforms.TransformType.FIXED, (Object)TransformUtils.create(2.0f, 2.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.55f));
        defaultItemBuilder.put((Object)ItemCameraTransforms.TransformType.HEAD, (Object)TransformUtils.create(0.0f, 13.0f, 7.0f, 0.0f, 180.0f, 0.0f, 1.0f));
        defaultItemBuilder.put((Object)ItemCameraTransforms.TransformType.THIRD_PERSON_RIGHT_HAND, (Object)thirdPerson);
        defaultItemBuilder.put((Object)ItemCameraTransforms.TransformType.THIRD_PERSON_LEFT_HAND, (Object)TransformUtils.flipLeft(thirdPerson));
        defaultItemBuilder.put((Object)ItemCameraTransforms.TransformType.FIRST_PERSON_RIGHT_HAND, (Object)firstPerson);
        defaultItemBuilder.put((Object)ItemCameraTransforms.TransformType.FIRST_PERSON_LEFT_HAND, (Object)TransformUtils.flipLeft(firstPerson));
        STAFF_STATE = new CCModelState((Map)defaultItemBuilder.build());
        thirdPerson = TransformUtils.create(0.0f, 3.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.55f);
        firstPerson = TransformUtils.create(1.13f, 3.2f, 1.13f, 0.0f, -90.0f, 25.0f, 0.68f);
        defaultItemBuilder = (ImmutableMap.Builder<ItemCameraTransforms.TransformType, TRSRTransformation>)ImmutableMap.builder();
        defaultItemBuilder.put((Object)ItemCameraTransforms.TransformType.GROUND, (Object)TransformUtils.create(-2.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.4f));
        defaultItemBuilder.put((Object)ItemCameraTransforms.TransformType.FIXED, (Object)TransformUtils.create(-3.0f, -3.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.65f));
        defaultItemBuilder.put((Object)ItemCameraTransforms.TransformType.HEAD, (Object)TransformUtils.create(0.0f, 13.0f, 7.0f, 0.0f, 180.0f, 0.0f, 1.0f));
        defaultItemBuilder.put((Object)ItemCameraTransforms.TransformType.THIRD_PERSON_RIGHT_HAND, (Object)thirdPerson);
        defaultItemBuilder.put((Object)ItemCameraTransforms.TransformType.THIRD_PERSON_LEFT_HAND, (Object)TransformUtils.flipLeft(thirdPerson));
        defaultItemBuilder.put((Object)ItemCameraTransforms.TransformType.FIRST_PERSON_RIGHT_HAND, (Object)firstPerson);
        defaultItemBuilder.put((Object)ItemCameraTransforms.TransformType.FIRST_PERSON_LEFT_HAND, (Object)TransformUtils.flipLeft(firstPerson));
        DR_SWORD_STATE = new CCModelState((Map)defaultItemBuilder.build());
        thirdPerson = TransformUtils.create(0.0f, 3.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.55f);
        firstPerson = TransformUtils.create(1.13f, 3.2f, 1.13f, 0.0f, -90.0f, 25.0f, 0.68f);
        defaultItemBuilder = (ImmutableMap.Builder<ItemCameraTransforms.TransformType, TRSRTransformation>)ImmutableMap.builder();
        defaultItemBuilder.put((Object)ItemCameraTransforms.TransformType.GROUND, (Object)TransformUtils.create(-2.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.4f));
        defaultItemBuilder.put((Object)ItemCameraTransforms.TransformType.FIXED, (Object)TransformUtils.create(-2.0f, -2.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.8f));
        defaultItemBuilder.put((Object)ItemCameraTransforms.TransformType.HEAD, (Object)TransformUtils.create(0.0f, 13.0f, 7.0f, 0.0f, 180.0f, 0.0f, 1.0f));
        defaultItemBuilder.put((Object)ItemCameraTransforms.TransformType.THIRD_PERSON_RIGHT_HAND, (Object)thirdPerson);
        defaultItemBuilder.put((Object)ItemCameraTransforms.TransformType.THIRD_PERSON_LEFT_HAND, (Object)TransformUtils.flipLeft(thirdPerson));
        defaultItemBuilder.put((Object)ItemCameraTransforms.TransformType.FIRST_PERSON_RIGHT_HAND, (Object)firstPerson);
        defaultItemBuilder.put((Object)ItemCameraTransforms.TransformType.FIRST_PERSON_LEFT_HAND, (Object)TransformUtils.flipLeft(firstPerson));
        WY_SWORD_STATE = new CCModelState((Map)defaultItemBuilder.build());
    }
}
