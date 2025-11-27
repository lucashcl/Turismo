package br.lucashcl.turismo.ui.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Store: ImageVector
    get() {
        if (_Store != null) return _Store!!

        _Store = ImageVector.Builder(
            name = "Store",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 960f,
            viewportHeight = 960f
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000))
            ) {
                moveTo(160f, 240f)
                verticalLineToRelative(-80f)
                horizontalLineToRelative(640f)
                verticalLineToRelative(80f)
                close()
                moveToRelative(0f, 560f)
                verticalLineToRelative(-240f)
                horizontalLineToRelative(-40f)
                verticalLineToRelative(-80f)
                lineToRelative(40f, -200f)
                horizontalLineToRelative(640f)
                lineToRelative(40f, 200f)
                verticalLineToRelative(80f)
                horizontalLineToRelative(-40f)
                verticalLineToRelative(240f)
                horizontalLineToRelative(-80f)
                verticalLineToRelative(-240f)
                horizontalLineTo(560f)
                verticalLineToRelative(240f)
                close()
                moveToRelative(80f, -80f)
                horizontalLineToRelative(240f)
                verticalLineToRelative(-160f)
                horizontalLineTo(240f)
                close()
                moveToRelative(-38f, -240f)
                horizontalLineToRelative(556f)
                close()
                moveToRelative(0f, 0f)
                horizontalLineToRelative(556f)
                lineToRelative(-24f, -120f)
                horizontalLineTo(226f)
                close()
            }
        }.build()

        return _Store!!
    }

private var _Store: ImageVector? = null

