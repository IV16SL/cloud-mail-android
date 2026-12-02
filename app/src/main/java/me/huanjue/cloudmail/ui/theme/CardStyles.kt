package me.huanjue.cloudmail.ui.theme

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * FlClash 风格卡片参数（手机端）：
 * 卡片圆角 34dp，内层区块 22dp，卡片之间垂直间距 16dp。
 * 底色用 surfaceContainer（比页面底色高一级），阴影只给 1dp，
 * 靠底色层级分层，不靠描边和重阴影。
 */
val FlCardCorner = 34.dp
val FlCardInnerCorner = 22.dp
val FlCardSpacing = 16.dp

/** 分组卡片：surfaceContainer 底色 + 34dp 圆角 + 1dp 阴影 */
@Composable
fun SectionCard(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(FlCardCorner),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainer
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        content = { content() }
    )
}
