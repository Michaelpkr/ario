
export default function Day7() {
  return (
      <div>
          <p>Tonight was about migration. Spotify's API had deprecated the data I actually needed, so I swapped the entire backend over to SoundCharts.</p>
          <p>In theory, this was the whole point of keeping things loosely coupled. Swap out one client, leave everything else alone. In practice, it took most of the night.</p>
          <p>The error that took the longest to track down wasn't even related to SoundCharts. The controller endpoint was returning a 404, and I couldn't figure out why the app started cleanly but the route didn't exist. Turned out Spring Boot 4 requires controller methods to be explicitly marked as public. They weren't. One word fix, hours of debugging.</p>
          <p>The other thing I learned tonight: when you see a CORS error, don't assume it's a CORS problem. Every single time this week, the CORS error was hiding something else entirely — a 404, a missing query parameter, a server that hadn't deployed yet. CORS errors are symptoms, not causes.</p>
          <p>Confirmed that SoundCharts gives me follower counts for Spotify artists on my current plan. That's the data I need to eventually put a value on an artist. Next session I'll wire that up.</p>
          <p>Michael</p>
      </div>
  )
}