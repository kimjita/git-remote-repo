package com.example.assignment01

import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = androidx.compose.ui.graphics.Color.White
                ) {
                    PotatoHeadApp()
                }
            }
        }
    }
}

@Composable
fun PotatoHeadApp() {
    // 상태 유지 (화면 회전 시 초기화 방지)
    var showArms by rememberSaveable { mutableStateOf(false) }
    var showEars by rememberSaveable { mutableStateOf(false) }
    var showEyebrows by rememberSaveable { mutableStateOf(false) }
    var showEyes by rememberSaveable { mutableStateOf(false) }
    var showGlasses by rememberSaveable { mutableStateOf(false) }
    var showHat by rememberSaveable { mutableStateOf(false) }
    var showMouth by rememberSaveable { mutableStateOf(false) }
    var showMustache by rememberSaveable { mutableStateOf(false) }
    var showNose by rememberSaveable { mutableStateOf(false) }
    var showShoes by rememberSaveable { mutableStateOf(false) }

    // 화면 방향 인식
    val orientation = LocalConfiguration.current.orientation

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // 요구사항 4: 학번/성명 표시
        Text(
            text = "학번: 202211285  이름: 김지태",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // 가로/세로 모드에 따른 레이아웃 분기
        if (orientation == Configuration.ORIENTATION_PORTRAIT) {
            // 세로 모드
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                DollImageGroup(
                    modifier = Modifier.weight(1f),
                    showArms, showEars, showEyebrows, showEyes, showGlasses,
                    showHat, showMouth, showMustache, showNose, showShoes
                )
                CheckboxGroup(
                    modifier = Modifier.fillMaxWidth(),
                    showArms, { showArms = it },
                    showEars, { showEars = it },
                    showEyebrows, { showEyebrows = it },
                    showEyes, { showEyes = it },
                    showGlasses, { showGlasses = it },
                    showHat, { showHat = it },
                    showMouth, { showMouth = it },
                    showMustache, { showMustache = it },
                    showNose, { showNose = it },
                    showShoes, { showShoes = it }
                )
            }
        } else {
            // 가로 모드
            Row(verticalAlignment = Alignment.CenterVertically) {
                DollImageGroup(
                    modifier = Modifier.weight(1f),
                    showArms, showEars, showEyebrows, showEyes, showGlasses,
                    showHat, showMouth, showMustache, showNose, showShoes
                )
                CheckboxGroup(
                    modifier = Modifier.weight(1f),
                    showArms, { showArms = it },
                    showEars, { showEars = it },
                    showEyebrows, { showEyebrows = it },
                    showEyes, { showEyes = it },
                    showGlasses, { showGlasses = it },
                    showHat, { showHat = it },
                    showMouth, { showMouth = it },
                    showMustache, { showMustache = it },
                    showNose, { showNose = it },
                    showShoes, { showShoes = it }
                )
            }
        }
    }
}

// 이미지들을 겹쳐서 보여주는 Composable (Box 사용)
@Composable
fun DollImageGroup(
    modifier: Modifier = Modifier,
    showArms: Boolean, showEars: Boolean, showEyebrows: Boolean, showEyes: Boolean,
    showGlasses: Boolean, showHat: Boolean, showMouth: Boolean, showMustache: Boolean,
    showNose: Boolean, showShoes: Boolean
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        // 기본 몸통
        Image(painterResource(id = R.drawable.body), contentDescription = "Body")

        // 체크 여부에 따라 이미지 표시
        if (showArms) Image(
            painterResource(id = R.drawable.arms),
            contentDescription = "Arms"
        )
        if (showEars) Image(
            painterResource(id = R.drawable.ears),
            contentDescription = "Ears"
        )
        if (showEyebrows) Image(
            painterResource(id = R.drawable.eyebrows),
            contentDescription = "Eyebrows"
        )
        if (showEyes) Image(
            painterResource(id = R.drawable.eyes),
            contentDescription = "Eyes"
        )
        if (showGlasses) Image(
            painterResource(id = R.drawable.glasses),
            contentDescription = "Glasses"
        )
        if (showHat) Image(
            painterResource(id = R.drawable.hat),
            contentDescription = "Hat"
        )
        if (showMouth) Image(
            painterResource(id = R.drawable.mouth),
            contentDescription = "Mouth"
        )
        if (showMustache) Image(
            painterResource(id = R.drawable.mustache),
            contentDescription = "Mustache"
        )
        if (showNose) Image(
            painterResource(id = R.drawable.nose),
            contentDescription = "Nose"
        )
        if (showShoes) Image(
            painterResource(id = R.drawable.shoes),
            contentDescription = "Shoes"
        )
    }
}

// 체크박스들을 2열로 배치하는 Composable
@Composable
fun CheckboxGroup(
    modifier: Modifier = Modifier,
    showArms: Boolean, onArmsChange: (Boolean) -> Unit,
    showEars: Boolean, onEarsChange: (Boolean) -> Unit,
    showEyebrows: Boolean, onEyebrowsChange: (Boolean) -> Unit,
    showEyes: Boolean, onEyesChange: (Boolean) -> Unit,
    showGlasses: Boolean, onGlassesChange: (Boolean) -> Unit,
    showHat: Boolean, onHatChange: (Boolean) -> Unit,
    showMouth: Boolean, onMouthChange: (Boolean) -> Unit,
    showMustache: Boolean, onMustacheChange: (Boolean) -> Unit,
    showNose: Boolean, onNoseChange: (Boolean) -> Unit,
    showShoes: Boolean, onShoesChange: (Boolean) -> Unit
) {
    Row(modifier = modifier) {
        // 왼쪽 열
        Column(modifier = Modifier.weight(1f)) {
            LabeledCheckbox("arms", showArms, onArmsChange)
            LabeledCheckbox("eyebrows", showEyebrows, onEyebrowsChange)
            LabeledCheckbox("glasses", showGlasses, onGlassesChange)
            LabeledCheckbox("mouth", showMouth, onMouthChange)
            LabeledCheckbox("nose", showNose, onNoseChange)
        }
        // 오른쪽 열
        Column(modifier = Modifier.weight(1f)) {
            LabeledCheckbox("ears", showEars, onEarsChange)
            LabeledCheckbox("eyes", showEyes, onEyesChange)
            LabeledCheckbox("hat", showHat, onHatChange)
            LabeledCheckbox("mustache", showMustache, onMustacheChange)
            LabeledCheckbox("shoes", showShoes, onShoesChange)
        }
    }
}

// 재사용 가능한 CheckBox와 TextBox Composable
@Composable
fun LabeledCheckbox(label: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Checkbox(
            checked = checked,
            onCheckedChange = onCheckedChange
        )
        Text(text = label, modifier = Modifier.padding(start = 4.dp))
    }
}

@Preview
@Composable
private fun potatoHeadPreview() {
    PotatoHeadApp()
}