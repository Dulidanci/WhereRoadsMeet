package io.github.dulidanci.whereroadsmeet.level.world;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.GridPoint3;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.Vector3;
import io.github.dulidanci.whereroadsmeet.asset.AssetManagerWrapper;
import io.github.dulidanci.whereroadsmeet.level.entity.Entity;
import io.github.dulidanci.whereroadsmeet.level.world.render.RenderableBlock;
import io.github.dulidanci.whereroadsmeet.screen.Direction;

public class WorldRenderer {
    public static final float RENDER_SCALE = 4f;
    private static final Vector2[] ROTATIONAL_TRANSLATION = new Vector2[] {
        new Vector2(11, 0),
        new Vector2(20, 0),
        new Vector2(31, 5),
        new Vector2(31, 11),
        new Vector2(20, 16),
        new Vector2(11, 16),
        new Vector2(0, 11),
        new Vector2(0, 5),
    };
    private static final float[] TRANSPARENCY = new float[] {0.4f, 0.55f, 0.25f, 0.0f};
    private static final boolean RENDER_CORNERS = false;

    public static void drawEntity(SpriteBatch batch, float delta, Vector3 vector, Direction direction, Entity entity) {

    }

    public static void drawBlock(SpriteBatch batch, float delta, Direction direction, RenderableBlock renderableBlock) {
        Vector3 vector = renderableBlock.position;
        calculatePosition(vector, direction);
        drawTexture(batch, vector, direction, AssetManagerWrapper.BLOCK_ATLAS, renderableBlock.block.getId());

        if (renderableBlock.smallShadow) {
            batch.setColor(0f, 0f, 0f, TRANSPARENCY[direction.ordinal() * 3 % 8 / 2]);
            drawTexture(batch, vector, direction, AssetManagerWrapper.BLOCK_ATLAS, "small_shadow");
        }

        if (renderableBlock.largeShadow) {
            batch.setColor(0f, 0f, 0f, TRANSPARENCY[(direction.ordinal() * 7 % 8 / 2 + 1) % 4]);
            drawTexture(batch, vector, direction, AssetManagerWrapper.BLOCK_ATLAS, "large_shadow");
        }

        batch.setColor(1f, 1f, 1f, 1f);

        if (renderableBlock.smallFrontEdge) {
            drawTexture(batch, vector, direction, AssetManagerWrapper.BLOCK_ATLAS, "small_front_edge");
        }

        if (renderableBlock.largeFrontEdge) {
            drawTexture(batch, vector, direction, AssetManagerWrapper.BLOCK_ATLAS, "large_front_edge");
        }

        if (renderableBlock.smallBackEdge) {
            drawTexture(batch, vector, direction, AssetManagerWrapper.BLOCK_ATLAS, "small_back_edge");
        }

        if (renderableBlock.largeBackEdge) {
            drawTexture(batch, vector, direction, AssetManagerWrapper.BLOCK_ATLAS, "large_back_edge");
        }

        /// DEBUG
        if (RENDER_CORNERS) {
            drawTexture(batch, vector, direction, AssetManagerWrapper.BLOCK_ATLAS, "corners");
        }
    }

    public static void drawTexture(SpriteBatch batch, Vector3 vector, Direction direction, String atlas, String path) {
        TextureRegion texture = AssetManagerWrapper.getTexture(atlas, path);
        batch.draw(texture, vector.x, vector.y,
            texture.getRegionWidth() * RENDER_SCALE / 2, texture.getRegionHeight() * RENDER_SCALE / 2,
            texture.getRegionWidth() * RENDER_SCALE, texture.getRegionHeight() * RENDER_SCALE,
            direction.ordinal() % 2 == 1 ? -1 : 1, 1, 0);
    }

    public static void calculatePosition(Vector3 vector, Direction direction) {
        vector
            .mul(direction.getTransformationMatrix())
            .sub(ROTATIONAL_TRANSLATION[direction.ordinal()].x, ROTATIONAL_TRANSLATION[direction.ordinal()].y, 0f)
            .scl(RENDER_SCALE);
    }

    public static Vector3 calculateNewPosition(GridPoint3 grid, Direction direction) {
        return new Vector3(grid.x, grid.y, grid.z)
            .mul(direction.getTransformationMatrix())
            .sub(ROTATIONAL_TRANSLATION[direction.ordinal()].x, ROTATIONAL_TRANSLATION[direction.ordinal()].y, 0f)
            .scl(RENDER_SCALE);
    }
}
