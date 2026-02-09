import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.polishnet.captureattendance.route.AppRoutes
import com.polishnet.captureattendance.screen.Counter
import com.polishnet.captureattendance.screen.MaleAndFemaleCounter

@Composable
fun RootNavHost(
    navController: NavHostController
) {

    NavHost(
        navController = navController,
        startDestination = AppRoutes.Route.MALEFEMALECOUNTERSCREEN
    ) {

        composable(AppRoutes.Screen.CounterScreen.route) {
           Counter()
        }



        composable(AppRoutes.Screen.MaleFemaleCounterScreen.route) {
            MaleAndFemaleCounter()
        }

    }

}