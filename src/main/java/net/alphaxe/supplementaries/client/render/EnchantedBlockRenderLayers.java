
package net.alphaxe.supplementaries.client.render;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.TextureTransform;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.item.ItemRenderer;
import net.minecraft.util.Identifier;

public final class EnchantedBlockRenderLayers {

    private EnchantedBlockRenderLayers() {}

    private static final RenderPipeline.Snippet MATRICES_PROJECTION =
            RenderPipeline.builder()
                    .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
                    .withUniform("Projection", UniformType.UNIFORM_BUFFER)
                    .buildSnippet();

    private static final RenderPipeline.Snippet FOG =
            RenderPipeline.builder()
                    .withUniform("Fog", UniformType.UNIFORM_BUFFER)
                    .buildSnippet();

    private static final RenderPipeline.Snippet GLOBALS =
            RenderPipeline.builder()
                    .withUniform("Globals", UniformType.UNIFORM_BUFFER)
                    .buildSnippet();

    private static final RenderPipeline BOOKSHELF_GLINT_PIPELINE =
            RenderPipelines.register(
                    RenderPipeline.builder(
                                    MATRICES_PROJECTION,
                                    FOG,
                                    GLOBALS
                            )
                            .withLocation(Identifier.of(
                                    "supplementaries",
                                    "pipeline/enchanted_bookshelf_glint"
                            ))
                            .withVertexShader("core/glint")
                            .withFragmentShader(Identifier.of("supplementaries", "core/enchanted_glint"))
                            .withSampler("Sampler0")
                            .withDepthWrite(false)
                            .withCull(false)
                            .withDepthTestFunction(
                                    DepthTestFunction.LEQUAL_DEPTH_TEST
                            )
                            .withBlend(
                                    com.mojang.blaze3d.pipeline.BlendFunction.GLINT
                            )
                            .withVertexFormat(
                                    VertexFormats.POSITION_TEXTURE,
                                    VertexFormat.DrawMode.QUADS
                            )
                            .build()
            );

    public static final RenderLayer BOOKSHELF_GLINT =
            RenderLayer.of(
                    "supplementaries_enchanted_bookshelf_glint",
                    RenderSetup.builder(BOOKSHELF_GLINT_PIPELINE)
                            .texture(
                                    "Sampler0",
                                    ItemRenderer.ITEM_ENCHANTMENT_GLINT
                            )
                            .textureTransform(TextureTransform.GLINT_TEXTURING)
                            .build()
            );
}
