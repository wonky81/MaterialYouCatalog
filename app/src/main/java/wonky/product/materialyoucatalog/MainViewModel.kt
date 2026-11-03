package wonky.product.materialyoucatalog

import android.app.Application
import androidx.compose.material3.ColorScheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import wonky.product.materialyoucatalog.ui.theme.blue.BlueDarkColors
import wonky.product.materialyoucatalog.ui.theme.blue.BlueLightColors
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import wonky.product.materialyoucatalog.core.PrefHelper
import wonky.product.materialyoucatalog.core.PrefHelper.AdCountsDefault
import wonky.product.materialyoucatalog.core.PrefHelper.PREF_KEY_AD_COUNTS
import wonky.product.materialyoucatalog.core.PrefHelper.get
import wonky.product.materialyoucatalog.core.PrefHelper.operation
import wonky.product.materialyoucatalog.core.PrefHelper.put
import wonky.product.materialyoucatalog.ui.drawer.DrawerMenu
import wonky.product.materialyoucatalog.ui.theme.deeporange.DeepOrangeDarkColors
import wonky.product.materialyoucatalog.ui.theme.deeporange.DeepOrangeLightColors
import wonky.product.materialyoucatalog.ui.theme.green.GreenDarkColors
import wonky.product.materialyoucatalog.ui.theme.green.GreenLightColors
import wonky.product.materialyoucatalog.ui.theme.red.RedDarkColors
import wonky.product.materialyoucatalog.ui.theme.red.RedLightColors
import wonky.product.materialyoucatalog.ui.theme.teal.TealDarkColors
import wonky.product.materialyoucatalog.ui.theme.teal.TealLightColors
import javax.inject.Inject


val DEFAULT_THEME = CatalogTheme.RED_THEME.name

enum class CatalogTheme(
    val paletteName: String,
    val lightColorScheme: ColorScheme,
    val darkColorScheme: ColorScheme
) {
    RED_THEME("RED", RedLightColors, RedDarkColors),
    TEAL_THEME("TEAL", TealLightColors, TealDarkColors),
    BLUE_THEME("BLUE", BlueLightColors, BlueDarkColors),
    DEEP_ORANGE_THEME("ORANGE", DeepOrangeLightColors, DeepOrangeDarkColors),
    GREEN_THEME("GREEN", GreenLightColors, GreenDarkColors)
}


@HiltViewModel
class MainViewModel @Inject constructor(private val app: Application) : ViewModel() {


    private val _menuList = MutableStateFlow(
        listOf(
            DrawerMenu.Palette,
            DrawerMenu.Fonts,
            DrawerMenu.Buttons,
            DrawerMenu.SwipeToDismiss,
            DrawerMenu.ProgressIndicators,
            DrawerMenu.Snackbars,
            DrawerMenu.Cards,
            DrawerMenu.Dialogs,
            DrawerMenu.Tooltips,
            DrawerMenu.Badges,
            DrawerMenu.Tab,
            DrawerMenu.Carousel,
            DrawerMenu.BottomSheets,
            DrawerMenu.Lists,
            DrawerMenu.AppBar,
            DrawerMenu.NavigationRail,
            DrawerMenu.SearchBar,
            DrawerMenu.Chips,
            DrawerMenu.Sliders,
            DrawerMenu.DatePickers,
            DrawerMenu.Checkboxes,
            DrawerMenu.RadioButtons,
            DrawerMenu.Switches,
            DrawerMenu.TimePickers,
            DrawerMenu.TextFields,
            DrawerMenu.AnimatedVisibility,
            DrawerMenu.AnimatedAsState,
            DrawerMenu.AnimatedContent,
            DrawerMenu.ColumnAndRow,
            DrawerMenu.Box,
            DrawerMenu.Dividers,
            DrawerMenu.SamsungAlarm,
            DrawerMenu.CircularCarousel,
            DrawerMenu.FacebookLogin,
            DrawerMenu.GoogleMail,
            DrawerMenu.TravelHome,
            DrawerMenu.FinanceDashboard,
            DrawerMenu.WellnessRoutine,
            DrawerMenu.SpaceExplorer,
        )
    )

    val menuList = _menuList.asStateFlow()

    var _selectedMenuInDrawer = MutableStateFlow<DrawerMenu>(DrawerMenu.Home)
    var selectedMenuInDrawer = _selectedMenuInDrawer.asStateFlow()

//    var _selectedMenuRouteInDrawer = MutableStateFlow(DrawerMenu.Home.route)
//    var selectedMenuRouteInDrawer = _selectedMenuRouteInDrawer.asStateFlow()

//    fun setSelectedMenuRouteInDrawer(route: String) {
//        _selectedMenuRouteInDrawer.value = route
//    }

    fun setSelectedMenuInDrawer(menu: DrawerMenu) {
        _selectedMenuInDrawer.value = menu
    }

    private val _adCounts = MutableStateFlow(
        PrefHelper.prefs(app.applicationContext)
            .get(PrefHelper.PREF_KEY_AD_COUNTS, AdCountsDefault) as Int
    )


    val currentTheme = mutableStateOf(
        PrefHelper.prefs(app.applicationContext)
            .get(PrefHelper.KEY_CURRENT_THEME, DEFAULT_THEME) as String
    )

    fun setCurrentTheme(theme: String) {
        currentTheme.value = theme
        PrefHelper.prefs(app.applicationContext).operation {
            it.put(Pair(PrefHelper.KEY_CURRENT_THEME, theme))
        }
    }

    fun checkShowAd(): Boolean {
        _adCounts.value++
        PrefHelper.prefs(app.applicationContext).operation {
            it.put(Pair(PREF_KEY_AD_COUNTS, _adCounts.value))
        }
        return _adCounts.value % 6 == 0
    }
}
